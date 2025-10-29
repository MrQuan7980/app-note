package com.example.noteapp.clear_architecture.presentation.note.fragment.home

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.noteapp.R
import com.example.noteapp.clear_architecture.presentation.auth.sign_in.SignInActivity
import com.example.noteapp.clear_architecture.presentation.note.fragment.all.AllNotesFragment
import com.example.noteapp.clear_architecture.presentation.note.fragment.folder.FolderFragment
import com.example.noteapp.component.ButtonItem
import com.example.noteapp.component.intentActivity
import com.example.noteapp.databinding.ActivityHomeBinding
import com.example.noteapp.databinding.EditButtonItemBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeNotesActivity : AppCompatActivity() {
    private lateinit var binding : ActivityHomeBinding
    private val homeViewModel : HomeViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initButtonMenuBar()
        observeHomeState()
    }
    private fun initButtonMenuBar() {
        val buttonBarItems = listOf(
            ButtonItem(binding.buttonItemAll, "All", 0),
            ButtonItem(binding.buttonItemFolder, "Folder", 1),
        )
        var selectedPosition = 0

        buttonBarItems.forEachIndexed { index, item ->
            setUpButtonItem(item.binding, item.text, selectedPosition)
            setUpFragment(AllNotesFragment())
            item.binding.root.setOnClickListener {
                selectedPosition = index
                buttonBarItems.forEach { otherItem ->
                    setUpButtonItem(otherItem.binding, otherItem.text, selectedPosition)
                }
                when(index) {
                    0 -> setUpFragment(AllNotesFragment())
                    1 -> setUpFragment(FolderFragment())
                }
            }
        }
    }
    private fun setUpButtonItem(itemBinding : EditButtonItemBinding, text : String, selectPosition : Int) {
        val position = when (itemBinding) {
            binding.buttonItemAll -> 0
            binding.buttonItemFolder -> 1
            else -> -1
        }
        val isSelected = position == selectPosition
        val colors = intArrayOf(
            ContextCompat.getColor(this,R.color.color_surface),
            ContextCompat.getColor(this,  R.color.color_yellow)
        )
        itemBinding.apply {
            title.text = text
            title.setTextColor(colors[if (isSelected) 1 else 0])
            indicator.visibility = if (isSelected) View.VISIBLE else View.INVISIBLE
        }
    }
    private fun setUpFragment(fragment: Fragment) {
        val  fragmentManager = supportFragmentManager
        val fragmentTransaction = fragmentManager.beginTransaction()

        fragmentTransaction.replace(R.id.frameLayoutMain, fragment)
        fragmentTransaction.commit()
    }
    private fun observeHomeState() {
        lifecycleScope.launchWhenCreated {
            homeViewModel.homeState.collect { state ->
                when (state) {
                    is HomeState.Idle -> {}
                    is HomeState.Loading -> {}
                    is HomeState.Success -> {
                        Log.d("USER_INFORMATION", state.user.toString())
                    }
                    is HomeState.ClearDataStore -> {
                        Log.d("CLEAR_DATA_STORE", "Success")
                        intentActivity<SignInActivity>()
                    }
                    is HomeState.Error -> {}
                }
            }
        }
    }
}
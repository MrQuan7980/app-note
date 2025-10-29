package com.example.noteapp.component

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.media.Image
import android.text.InputType
import android.text.method.PasswordTransformationMethod
import android.util.Patterns
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import androidx.core.content.ContextCompat.startActivity
import com.example.noteapp.R
import com.example.noteapp.component.setMessage
import kotlin.jvm.java

inline fun <reified T : Activity> Context.intentActivity() {
    val intent = Intent(this, T::class.java)
    startActivity(intent)
}

fun Context.setMessage (toast : String) {
    Toast.makeText(this, toast, Toast.LENGTH_LONG).show()
}

fun Context.setProgressbar(button : View, progressbar : ProgressBar, loading : Boolean) {
    if (loading) {
        button.visibility = View.GONE
        progressbar.visibility = View.VISIBLE
    } else {
        button.visibility = View.VISIBLE
        progressbar.visibility = View.GONE
    }
}

inline fun <reified T : Activity> intentActivityAndData(context: Context, key : String, value : String) {
    val intent = Intent(context, T::class.java)
    intent.putExtra(key, value)
    context.startActivity(intent)
}

fun Context.validateSignUp(firstName : String, lastName : String, email : String, phone : String, password : String) : Boolean {
    if (firstName.isEmpty()) {
        setMessage("Please enter first name")
        return false
    } else if (lastName.isEmpty()) {
        setMessage("Please enter last name")
        return false
    } else if (email.isEmpty()) {
        setMessage("Please enter first email")
        return false
    } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
        setMessage("Please enter valid email")
        return false
    } else if (phone.isEmpty()) {
        setMessage("Please enter phone")
        return false
    } else if (password.isEmpty()) {
        setMessage("Please enter password")
        return false
    } else if (password.length < 6) {
        setMessage("Password must be at least 6 characters")
        return false
    } else {
        return true
    }
}

fun Context.validateSignIn(email : String, password : String) : Boolean {
    if (email.isEmpty()) {
        setMessage("Please enter first email")
        return false
    } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
        setMessage("Please enter valid email")
        return false
    } else if (password.isEmpty()) {
        setMessage("Please enter password")
        return false
    } else if (password.length < 6) {
        setMessage("Password must be at least 6 characters")
        return false
    } else {
        return true
    }
}

fun Context.sumOtp (
    numberOne : String,
    numberTwo : String,
    numberThree : String,
    numberFour : String,
    numberFive : String
) : String {
    return numberOne + numberTwo + numberThree + numberFour + numberFive
}


fun Context.validatePassword (password : String) : Boolean {
    if (password.isEmpty()) {
        setMessage("Please enter your password")
        return false
    } else if (password.length < 6) {
        setMessage("Password must be at least 6 characters")
        return false
    } else {
        return true
    }
}


fun Context.displayPassword (icon : ImageView, password : EditText) {
    var visibility = false
    password.transformationMethod = PasswordTransformationMethod.getInstance()

    password.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
    icon.setOnClickListener {
        visibility = !visibility
        password.transformationMethod = if (visibility) null else PasswordTransformationMethod.getInstance()
        password.setSelection(password.text.length)
        password.invalidate()
        icon.setImageResource(if (visibility) R.drawable.icon_open_hide else R.drawable.icon_off_hide)
    }
}

















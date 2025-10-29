package com.example.noteapp.broadcast_received

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import android.util.Log
import android.widget.Toast

class NetworkStatus (private val context: Context) {
    private val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

    private val networkCallback = object : ConnectivityManager.NetworkCallback() {
        override fun onAvailable(network: Network) {
            super.onAvailable(network)
            Toast.makeText(context, "Đã kết nối mạng" , Toast.LENGTH_LONG).show()
        }

        override fun onLost(network: Network) {
            super.onLost(network)
            Toast.makeText(context, "Mất kết nối mạng", Toast.LENGTH_LONG).show()
        }
    }

    fun registerCallback() {
        val request = NetworkRequest.Builder()
            .addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET).build()
        connectivityManager.registerNetworkCallback(request, networkCallback)
    }

    fun unregisterCallBack() {
        try {
            connectivityManager.unregisterNetworkCallback(networkCallback)
        }catch (e : Exception) {
            Log.d("NetworkMonitor", "${e.printStackTrace()}")
        }
    }

}
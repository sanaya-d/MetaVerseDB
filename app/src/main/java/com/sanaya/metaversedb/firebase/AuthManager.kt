package com.sanaya.metaversedb.firebase

import com.google.firebase.auth.FirebaseAuth

object AuthManager {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    fun signInAnonymously(
        onSuccess: (String) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        auth.signInAnonymously()
            .addOnSuccessListener { result ->
                val userId = result.user?.uid

                if (userId != null) {
                    onSuccess(userId)
                } else {
                    onFailure(Exception("Anonymous sign-in returned no user ID"))
                }
            }
            .addOnFailureListener { exception ->
                onFailure(exception)
            }
    }
}
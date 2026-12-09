package com.sanaya.metaversedb.firebase

import com.google.firebase.firestore.FirebaseFirestore

object FirestoreManager {
    val db: FirebaseFirestore = FirebaseFirestore.getInstance()
}

package com.sanaya.metaversedb.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.sanaya.metaversedb.repository.CharacterRepository
import com.sanaya.metaversedb.repository.LocalRepository
import com.sanaya.metaversedb.repository.SyncRepository

class ExplorerViewModelFactory(
    private val characterRepository: CharacterRepository,
    private val localRepository: LocalRepository,
    private val syncRepository: SyncRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ExplorerViewModel::class.java)) {
            return ExplorerViewModel(
                characterRepository,
                localRepository,
                syncRepository
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

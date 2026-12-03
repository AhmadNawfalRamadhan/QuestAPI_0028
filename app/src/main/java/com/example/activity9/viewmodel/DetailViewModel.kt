package com.example.activity9.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.activity9.modeldata.DataSiswa
import com.example.activity9.repositori.RepositoryDataSiswa
import com.example.activity9.uicontroller.route.DestinasiDetail


sealed interface StatusUIDetail {
    data class Success(val satusiswa: DataSiswa) : StatusUIDetail

    object Error : StatusUIDetail

    object Loading : StatusUIDetail
}

class DetailViewModel(savedStateHandle: SavedStateHandle, private val repositoryDataSiswa: RepositoryDataSiswa):
    ViewModel() {

    private val idSiswa: Int = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    var statusUIDetail: StatusUIDetail by mutableStateOf(statusUIDetail.Loading)
        private set

    init {
        getSatuSiswa()
    }
}
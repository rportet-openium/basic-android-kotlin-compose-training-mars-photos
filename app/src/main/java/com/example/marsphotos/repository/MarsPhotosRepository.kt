package com.example.marsphotos.repository

import com.example.marsphotos.network.MarsApi
import com.example.marsphotos.network.MarsPhoto
import javax.inject.Inject

class MarsPhotosRepository @Inject constructor() {
    suspend fun getMarsPhotos(): List<MarsPhoto> {
        return MarsApi.retrofitService.getPhotos()
    }
}
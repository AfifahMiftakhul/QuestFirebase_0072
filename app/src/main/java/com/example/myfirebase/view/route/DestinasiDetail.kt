package com.example.myfirebase.view.route

import com.example.myfirebase.R

object DestinasiDetail : DestinasiNavigasi {
    override val route = "detail"
    override val titleRes = R.string.detail_siswa
    const val itemIdWithArgs = "itemId"
    val routeWithArgs = "$route/{$itemIdWithArgs}"
}

package com.example.myfirebase.view.route

import com.example.myfirebase.R

object DestinasiEdit : DestinasiNavigasi {
    override val route = "edit"
    override val titleRes = R.string.edit_siswa
    const val itemIdWithArgs = "itemId"
    val routeWithArgs = "$route/{$itemIdWithArgs}"
}

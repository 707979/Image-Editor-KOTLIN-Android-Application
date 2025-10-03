package com.minaamahmad624.photoediting.filters

import ja.minaamahmad624.imageEditor.PhotoFilter

interface FilterListener {
    fun onFilterSelected(photoFilter: PhotoFilter)
}
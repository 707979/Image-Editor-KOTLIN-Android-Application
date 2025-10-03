package ja.minaamahmad624.imageEditor

import android.graphics.Bitmap


interface OnSaveBitmap {
    fun onBitmapReady(saveBitmap: Bitmap)
}
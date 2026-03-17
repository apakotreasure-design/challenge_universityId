package ug.ac.ndejje.challenge_universityid

import android.graphics.Bitmap
import android.graphics.Color
import com.google.zxing.BarcodeFormat
import com.google.zxing.MultiFormatWriter

fun generateQRCode (text: String): Bitmap {
    val writer = MultiFormatWriter()

    val bitMatrix = writer.encode(
        text,
        BarcodeFormat.CODE_128,
        600,
        150
    )

    val width = bitMatrix.width
    val height = bitMatrix.height
    //painting the wrapped gift onto paper
    val bitmap = Bitmap.createBitmap(
        width,
        height,
        Bitmap.Config.RGB_565)

    for (x in 0 until width) {
        for (y in 0 until height) {
            bitmap.setPixel(
                x,
                y,
                if (bitMatrix.get(x, y)) Color.BLACK else Color.WHITE
            )
        }
    }
    return bitmap// return the finished and wrapped gift
}
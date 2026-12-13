package com.example.ui.components

import android.content.Context
import android.graphics.BitmapFactory
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.concurrent.ConcurrentHashMap

private val bitmapCache = ConcurrentHashMap<Int, ImageBitmap>()

private fun decodeSampledBitmap(
    context: Context,
    @DrawableRes resId: Int,
    maxDimensionPx: Int
): ImageBitmap? {
    bitmapCache[resId]?.let { return it }
    return runCatching {
        val boundsOpts = BitmapFactory.Options().apply {
            inJustDecodeBounds = true
            inScaled = false
        }
        BitmapFactory.decodeResource(context.resources, resId, boundsOpts)

        val rawMax = maxOf(boundsOpts.outWidth, boundsOpts.outHeight)
        var sampleSize = 1
        while (rawMax / sampleSize > maxDimensionPx) {
            sampleSize *= 2
        }

        val decodeOpts = BitmapFactory.Options().apply {
            inSampleSize = sampleSize
            inScaled = false
        }
        val bmp = BitmapFactory.decodeResource(context.resources, resId, decodeOpts)
            ?: return null
        val imageBitmap = bmp.asImageBitmap()
        bitmapCache[resId] = imageBitmap
        imageBitmap
    }.getOrNull()
}

@Composable
fun AsyncDrawableImage(
    @DrawableRes resId: Int,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    maxDimensionPx: Int = 960
) {
    val context = LocalContext.current.applicationContext
    val cached = bitmapCache[resId]
    val imageBitmap by produceState<ImageBitmap?>(initialValue = cached, key1 = resId) {
        if (value == null) {
            value = withContext(Dispatchers.IO) {
                decodeSampledBitmap(context, resId, maxDimensionPx)
            }
        }
    }

    val bmp = imageBitmap
    if (bmp != null) {
        Image(
            bitmap = bmp,
            contentDescription = contentDescription,
            contentScale = contentScale,
            modifier = modifier
        )
    } else {
        Box(
            modifier = modifier.background(MaterialTheme.colorScheme.surfaceVariant)
        )
    }
}

package com.example.app

import java.awt.Color
import java.io.File
import javax.imageio.ImageIO
import javafx.scene.image.PixelFormat
import javafx.scene.image.WritableImage

object ImageProcessor {
    private var bufferA: Array<IntArray>? = null // Imagen original
    private var bufferB: Array<IntArray>? = null // Imagen modificada
    private var width = 0
    private var height = 0

    fun load(file: File){
        val bufferedImage = ImageIO.read(file)
            ?: throw IllegalArgumentException("Archivo no soportado o corrupto.")

        width = bufferedImage.width
        height = bufferedImage.height

        bufferA = Array(height) { y ->
            IntArray(width) { x ->
                bufferedImage.getRGB(x, y)
            }
        }

        resetBufferB()
    }

    fun resetBufferB() {
        bufferB = bufferA?.map { it.copyOf() }?.toTypedArray()
    }

    fun swapBuffers() {
        val tmp = bufferA
        bufferA = bufferB
        bufferB = tmp
    }

    fun imageA(): WritableImage? {
        return matrixToImage(bufferA)
    }
    fun imageB(): WritableImage? {
        return matrixToImage(bufferB)
    }

    fun getWidth(): Int{
        return width
    }
    fun getHeight(): Int{
        return height
    }

    fun matrixToImage(matrix: Array<IntArray>?): WritableImage? {
        if (matrix.isNullOrEmpty()) return null
        val height = matrix.size
        val width = if (height > 0) matrix[0].size else 0
        val writableImage = WritableImage(width, height)

        // Flatten 2D matrix into a 1D IntArray for fast bulk writing
        val pixels = IntArray(width * height)
        for (y in 0 until height) {
            System.arraycopy(matrix[y], 0, pixels, y * width, width)
        }

        // Write all pixels in one call
        writableImage.pixelWriter.setPixels(
            0, 0, width, height,
            PixelFormat.getIntArgbInstance(),
            pixels,
            0, width
        )

        return writableImage
    }

    fun toGrayScale() {
        val src = bufferA
        val dst = bufferB

        if (src.isNullOrEmpty()) return
        if (dst.isNullOrEmpty()) return

        for (y in src.indices){
            for (x in src[y].indices){
                val color = Color(src[y][x], true)
                val gray = (0.299 * color.red + 0.587 * color.green + 0.114 * color.blue).toInt()
                dst[y][x] = Color(gray, gray, gray, color.alpha).rgb
            }
        }
    }
}
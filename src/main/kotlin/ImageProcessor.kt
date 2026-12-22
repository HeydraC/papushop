package com.example.app

import java.awt.Color
import java.io.File
import javax.imageio.ImageIO

object ImageProcessor {

    /**
     * Opens an image file and returns a 2D IntArray matrix [row (y)][col (x)]
     * containing packed ARGB integer values.
     */
    fun loadAsMatrix(file: File): Array<IntArray> {
        val bufferedImage = ImageIO.read(file)
            ?: throw IllegalArgumentException("Unsupported or corrupted image file.")

        val width = bufferedImage.width
        val height = bufferedImage.height

        return Array(height) { y ->
            IntArray(width) { x ->
                bufferedImage.getRGB(x, y)
            }
        }
    }

    /**
     * Example helper to inspect a specific pixel from the matrix.
     */
    fun describePixel(matrix: Array<IntArray>, x: Int, y: Int): String {
        val color = Color(matrix[y][x], true)
        return "Pixel ($x, $y) -> R:${color.red}, G:${color.green}, B:${color.blue}, A:${color.alpha}"
    }
}
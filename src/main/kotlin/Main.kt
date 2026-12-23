package com.example.app

import javafx.application.Application
import javafx.geometry.Insets
import javafx.geometry.Pos
import javafx.scene.Scene
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.image.ImageView
import javafx.scene.layout.HBox
import javafx.scene.layout.VBox
import javafx.stage.FileChooser
import javafx.stage.Stage
import java.io.File

class ImageApp : Application() {
    override fun start(stage: Stage) {
        val selectButton = Button("Seleccionar Imagen")
        val infoLabel = Label("No se ha seleccionado ninguna Imagen.")

        fun createImageView() = ImageView().apply {
            isPreserveRatio = true
            fitWidth = 420.0
            fitHeight = 400.0
        }

        val originalView = createImageView()
        val modifiedView = createImageView()

        val originalBox = VBox(8.0, Label("Original (Buffer A)"), originalView).apply {
            alignment = Pos.TOP_CENTER
        }
        val modifiedBox = VBox(8.0, Label("Modificada (Buffer B)"), modifiedView).apply {
            alignment = Pos.TOP_CENTER
        }

        val imagesRow = HBox(24.0, originalBox, modifiedBox).apply {
            alignment = Pos.CENTER
        }

        selectButton.setOnAction {
            val fileChooser = FileChooser().apply {
                title = "Open Image"
                extensionFilters.add(
                    FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg", "*.bmp")
                )
            }

            val selectedFile: File? = fileChooser.showOpenDialog(stage)
            if (selectedFile != null) {
                ImageProcessor.load(selectedFile)

                originalView.image = ImageProcessor.imageA()
                modifiedView.image = ImageProcessor.imageB()

                val h = ImageProcessor.getHeight()
                val w = ImageProcessor.getWidth()
                infoLabel.text = "${selectedFile.name} | Dimensiones: ${h}x${w}"
            }
        }

        val grayScaleButton = Button("Escala de grises")
        val resetButton     = Button("Restablecer")
        val swapButton      = Button("Intercambiar")

        grayScaleButton.setOnAction{
            ImageProcessor.toGrayScale()
            modifiedView.image = ImageProcessor.imageB()
        }

        resetButton.setOnAction{
            ImageProcessor.resetBufferB()
            modifiedView.image = ImageProcessor.imageB()
        }

        swapButton.setOnAction{
            ImageProcessor.swapBuffers()
            originalView.image = ImageProcessor.imageA()
            modifiedView.image = ImageProcessor.imageB()
        }

        val buttonsRow = HBox(8.0, grayScaleButton, resetButton, swapButton).apply {
            alignment = Pos.CENTER
        }

        val root = VBox(14.0, selectButton, infoLabel, imagesRow, buttonsRow).apply {
            padding = Insets(16.0)
            alignment = Pos.TOP_CENTER
        }

        stage.title = "Tarea 1 pdi"
        stage.scene = Scene(root, 920.0, 560.0)
        stage.show()
    }
}

fun main() {
    Application.launch(ImageApp::class.java)
}
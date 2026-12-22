package com.example.app

import javafx.application.Application
import javafx.geometry.Insets
import javafx.geometry.Pos
import javafx.scene.Scene
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.image.Image
import javafx.scene.image.ImageView
import javafx.scene.layout.VBox
import javafx.stage.FileChooser
import javafx.stage.Stage
import java.io.File

class ImageApp : Application() {
    override fun start(stage: Stage) {
        val selectButton = Button("Select Image")
        val infoLabel = Label("No image selected.")
        val imageView = ImageView().apply {
            isPreserveRatio = true
            fitWidth = 600.0
            fitHeight = 450.0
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
                // 1. Show the image in JavaFX
                imageView.image = Image(selectedFile.toURI().toString())

                // 2. Load the image as a 2D matrix using our other file
                val matrix = ImageProcessor.loadAsMatrix(selectedFile)
                val height = matrix.size
                val width = if (height > 0) matrix[0].size else 0
                val topLeft = if (width > 0) {
                    ImageProcessor.describePixel(matrix, 0, 0)
                } else "Empty"

                infoLabel.text = "${selectedFile.name} | Matrix: ${height}x${width} | $topLeft"
            }
        }

        val root = VBox(12.0, selectButton, infoLabel, imageView).apply {
            padding = Insets(16.0)
            alignment = Pos.TOP_CENTER
        }

        stage.title = "Kotlin Image Matrix Viewer"
        stage.scene = Scene(root, 680.0, 560.0)
        stage.show()
    }
}

fun main() {
    Application.launch(ImageApp::class.java)
}
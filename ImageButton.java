package com.example.herenciabotonesp7;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.io.File;
import java.net.URI;

public class ImageButton extends Button {

    private ImageView imageView;

    // Estilos base y presionado (sin sonido)
    private String baseStyle = "-fx-padding: 0; -fx-background-color: transparent;";
    private String pressedStyle = "-fx-padding: 0; -fx-background-color: transparent;";

    public ImageButton() {
        super();
        this.imageView = new ImageView();
        setGraphic(this.imageView);

        setStyle(this.baseStyle);

        // Listeners solo para el efecto visual de presión
        setOnMousePressed(event -> {
            if (pressedStyle != null && !pressedStyle.isEmpty()) {
                setStyle(pressedStyle);
            }
        });

        setOnMouseReleased(event -> {
            setStyle(baseStyle);
        });
    }

    // Método para definir la imagen
    public void defineImage(String imagePath, double width, double height) {
        try {
            URI imageUri = new File(imagePath).toURI();
            Image image = new Image(imageUri.toString());
            this.imageView.setImage(image);
            this.imageView.setFitWidth(width);
            this.imageView.setFitHeight(height);
            this.imageView.setPreserveRatio(true);
            setText(null);
        } catch (Exception e) {
            System.err.println("Error al cargar la imagen: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Método para definir los estilos visuales
    public void defineStyle(String baseStyle, String pressedStyle) {
        this.baseStyle = baseStyle;
        this.pressedStyle = pressedStyle;
        setStyle(this.baseStyle);
    }
}
package com.example.herenciabotonesp7;

import javafx.scene.control.Button;
import javafx.scene.shape.Shape;

public class ShapeButton extends Button {

    /** Almacena el estilo CSS cuando el botón no está presionado */
    private String baseStyle = "";
    /** Almacena el estilo CSS cuando el botón está presionado */
    private String pressedStyle = "";

    public ShapeButton(String text) {
        super(text);

        // Se activa cuando el mouse es presionado
        setOnMousePressed(event -> {
            if (pressedStyle != null && !pressedStyle.isEmpty()) {
                // Aplica el estilo "presionado"
                setStyle(pressedStyle);
            }
        });

        // Se activa cuando el mouse es soltado
        setOnMouseReleased(event -> {
            // Vuelve al estilo "base"
            setStyle(baseStyle);
        });
    }

    /**
     * Define la forma geométrica que tendrá el botón.
     */
    public void defineShape(Shape buttonShape) {
        setShape(buttonShape);

        // Calcula el tamaño exacto de la forma
        double width = buttonShape.getLayoutBounds().getWidth();
        double height = buttonShape.getLayoutBounds().getHeight();

        // Fija el tamaño del botón
        setMinSize(width, height);
        setPrefSize(width, height);
        setMaxSize(width, height);
    }


    public void defineStyle(String baseStyle, String pressedStyle) {
        this.baseStyle = baseStyle;
        this.pressedStyle = pressedStyle;
        setStyle(this.baseStyle); // Aplicar el estilo base inicial
    }
}
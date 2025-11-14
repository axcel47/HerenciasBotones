package com.example.herenciabotonesp7;

import javafx.scene.control.Button;

public class HoverEffectButton extends Button {

    private String baseStyle = "";
    private String hoverStyle = "";
    private String pressedStyle = ""; // <-- Nuevo estilo

    public HoverEffectButton(String text) {
        super(text);


        // Cuando se presiona, siempre usa el estilo "presionado"
        setOnMousePressed(e -> {
            if (pressedStyle != null && !pressedStyle.isEmpty()) {
                setStyle(pressedStyle);
            }
        });

        // Cuando se suelta, debe ir al estilo "hover"
        setOnMouseReleased(e -> {
            if (hoverStyle != null && !hoverStyle.isEmpty()) {
                setStyle(hoverStyle);
            }
        });

        // Cuando el mouse entra, se aplica "hover"
        setOnMouseEntered(e -> {
            if (hoverStyle != null && !hoverStyle.isEmpty()) {
                setStyle(hoverStyle);
            }
        });

        // Cuando el mouse sale, vuelve a "base"
        setOnMouseExited(e -> {
            setStyle(baseStyle);
        });
    }


    public void defineStyles(String baseStyle, String hoverStyle, String pressedStyle) {
        this.baseStyle = baseStyle;
        this.hoverStyle = hoverStyle;
        this.pressedStyle = pressedStyle;
        setStyle(this.baseStyle); // Aplicar el estilo base inicial
    }
}
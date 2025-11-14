package com.example.herenciabotonesp7;

import javafx.scene.control.Button;
import javafx.scene.media.AudioClip;
import java.io.File;
import java.net.URI;

public class SoundButton extends Button {

    private AudioClip hoverSound;
    private AudioClip clickSound;

    private String baseStyle = "";
    private String pressedStyle = "";

    public SoundButton(String text) {
        super(text);

        // Listener de Sonido (Hover)
        setOnMouseEntered(event -> {
            if (hoverSound != null) {
                hoverSound.play();
            }
        });


        // Se activa cuando el mouse es presionado
        setOnMousePressed(event -> {
            // 1. Reproduce el sonido de clic
            if (clickSound != null) {
                clickSound.play();
            }

            // 2. Aplica el estilo "presionado"
            if (pressedStyle != null && !pressedStyle.isEmpty()) {
                setStyle(pressedStyle);
            }
        });


        // Se activa cuando el mouse es soltado
        setOnMouseReleased(event -> {
            setStyle(baseStyle); // Vuelve al estilo "base"
        });
    }

    public void defineSounds(String hoverSoundPath, String clickSoundPath) {
        try {
            if (hoverSoundPath != null && !hoverSoundPath.isEmpty()) {
                URI hoverUri = new File(hoverSoundPath).toURI();
                this.hoverSound = new AudioClip(hoverUri.toString());
            }
            if (clickSoundPath != null && !clickSoundPath.isEmpty()) {
                URI clickUri = new File(clickSoundPath).toURI();
                this.clickSound = new AudioClip(clickUri.toString());
            }
        } catch (Exception e) {
            System.err.println("Error al cargar los sonidos: " + e.getMessage());
        }
    }


    public void defineStyle(String baseStyle, String pressedStyle) {
        this.baseStyle = baseStyle;
        this.pressedStyle = pressedStyle;
        setStyle(this.baseStyle); // Aplicar el estilo base inicial
    }
}
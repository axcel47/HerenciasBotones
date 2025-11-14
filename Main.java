package com.example.herenciabotonesp7;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox; // <-- NUEVO Import
import javafx.scene.control.Button; // <-- NUEVO Import
import javafx.scene.shape.Ellipse;


public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {

        // --- Layout Principal ---
        VBox root = new VBox(25);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #F0F0F0;");

        // --- 1. ShapeButton (Elipse) ---
        Ellipse elipse = new Ellipse(100, 50);
        ShapeButton shapeBtn = new ShapeButton("Elipse");
        shapeBtn.defineShape(elipse);

        String baseShape = "-fx-background-color: #9B59B6; -fx-text-fill: white; -fx-font-weight: bold;";
        String pressedShape = "-fx-background-color: #734082; -fx-text-fill: white; -fx-font-weight: bold; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.4), 10, 0, 0, 5);";
        shapeBtn.defineStyle(baseShape, pressedShape);


        // --- 2. SoundButton ---
        SoundButton soundBtn = new SoundButton("Yoshi");
        soundBtn.defineSounds("sounds/yoshi.wav", "sounds/yoshiSalto.wav");
        soundBtn.setPrefWidth(200);

        String baseSound = "-fx-background-color: #E0E0E0; -fx-border-color: #BDBDBD; -fx-border-width: 1;";
        String pressedSound = "-fx-background-color: #BDBDBD; -fx-border-color: #9E9E9E; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 5, 0, 0, 2);";
        soundBtn.defineStyle(baseSound, pressedSound);


        // --- 3. ImageButton ---
        ImageButton imageBtn = new ImageButton();
        imageBtn.defineImage("icons/yoshi.png", 100, 100);

        String baseImage = "-fx-padding: 3; -fx-background-color: transparent;";
        String pressedImage = "-fx-padding: 3; -fx-background-color: rgba(0, 0, 0, 0.1); -fx-background-radius: 50;";
        imageBtn.defineStyle(baseImage, pressedImage);


        // --- 4. HoverEffectButton ---
        HoverEffectButton hoverBtn = new HoverEffectButton("Botón con Estilo");
        hoverBtn.setPrefWidth(400);

        String baseHover = "-fx-background-color: #008CBA; -fx-text-fill: white; -fx-font-size: 14px; -fx-border-radius: 5; -fx-background-radius: 5;";
        String hoverHover = "-fx-background-color: #005F7A; -fx-text-fill: white; -fx-font-size: 14px; -fx-border-radius: 5; -fx-background-radius: 5; -fx-scale-x: 1.05; -fx-scale-y: 1.05;";
        String pressedHover = "-fx-background-color: #004C64; -fx-text-fill: white; -fx-font-size: 14px; -fx-border-radius: 5; -fx-background-radius: 5; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.4), 10, 0, 0, 5);";
        hoverBtn.defineStyles(baseHover, hoverHover, pressedHover);


        // --- 5. Button Group (HBox) ---
        // 1. Se cre el contenedor HBox
        HBox buttonGroup = new HBox();
        buttonGroup.setAlignment(Pos.CENTER); // Centramos los botones

        // 2. Se define el estilo CSS de tu imagen para los botones
        String btnGroupStyle = "-fx-background-color: #04AA6D; " +
                "-fx-border-color: none; " +
                "-fx-text-fill: white; " +
                "-fx-padding: 15px 32px; " +
                "-fx-text-align: center; " +
                "-fx-font-size: 16px; " +
                "-fx-cursor: pointer;";

        // 3. Se crean botones estándar y les aplicamos el estilo
        Button btn1 = new Button("Inicio");
        Button btn2 = new Button("Editar");
        Button btn3 = new Button("Herramientas");
        Button btn4 = new Button("Ayuda");

        btn1.setStyle(btnGroupStyle);
        btn2.setStyle(btnGroupStyle);
        btn3.setStyle(btnGroupStyle);
        btn4.setStyle(btnGroupStyle);

        // 4. Se agregan los botones al contenedor HBox
        buttonGroup.getChildren().addAll(btn1, btn2, btn3, btn4);


        // Se reemplaza stateBtn por buttonGroup
        root.getChildren().addAll(shapeBtn, soundBtn, imageBtn, hoverBtn, buttonGroup);

        // --- Configura y muestra la Escena/Ventana ---
        Scene scene = new Scene(root, 600, 750);
        primaryStage.setTitle("Demo de Botones Personalizados");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
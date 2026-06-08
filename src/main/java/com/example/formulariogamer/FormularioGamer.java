package com.example.formulariogamer;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.geometry.Pos;

public class FormularioGamer extends Application {

    private TextField txtNumero1;
    private TextField txtNumero2;

    private ComboBox<String> cmbOperacion;

    private Button btnCalcular;
    private Button btnLimpiarCalculo;

    private Label lblResultado;

    @Override
    public void start(Stage stage) {

        Label titulo = new Label("ENCUESTA GAMER");

        titulo.setStyle(
                "-fx-font-size: 24px;" +
                        "-fx-font-weight: bold;"
        );

        titulo.setMaxWidth(Double.MAX_VALUE);

        titulo.setAlignment(javafx.geometry.Pos.CENTER);


        Label lblNombre = new Label("Nombre:");
        TextField txtNombre = new TextField();

        Label lblEdad = new Label("Edad:");
        TextField txtEdad = new TextField();

        Label lblJuego = new Label("Juego favorito:");
        ComboBox<String> cmbJuego = new ComboBox<>();

        cmbJuego.getItems().addAll(
                "Minecraft",
                "Friday Night Funkin",
                "Roblox",
                "Rocket League",
                "WindSwept"
        );

        Label lblGenero = new Label("Género favorito:");

        ListView<String> listaGeneros = new ListView<>();

        listaGeneros.getItems().addAll(
                "Acción",
                "Terror",
                "Música",
                "RPG",
                "Plataformas"
        );

        listaGeneros.setPrefHeight(120);

        Button btnRegistrar = new Button("Registrar");
        Button btnLimpiarEncuesta = new Button("Limpiar Encuesta");

        btnRegistrar.setStyle(
                "-fx-background-color: #3498db;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;"
        );

        btnLimpiarEncuesta.setStyle(
                "-fx-background-color: #3498db;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;"
        );

        // calcular

        Label lblNumero1 = new Label("Número 1:");
        txtNumero1 = new TextField();

        Label lblNumero2 = new Label("Número 2:");
        txtNumero2 = new TextField();

        Label lblOperacion = new Label("Operación:");

        cmbOperacion = new ComboBox<>();
        cmbOperacion.getItems().addAll(
                "Suma",
                "Resta",
                "Multiplicación",
                "División"
        );

        btnCalcular = new Button("Calcular");
        btnLimpiarCalculo = new Button("Limpiar Cálculo");


        btnCalcular.setStyle(
                "-fx-background-color: #2ecc71;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;"
        );

        btnLimpiarCalculo.setStyle(
                "-fx-background-color: #2ecc71;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;"
        );


        lblResultado = new Label("Resultado:");

        // panel encuesta

        VBox panelEncuesta = new VBox(10);

        panelEncuesta.getChildren().addAll(
                lblNombre,
                txtNombre,
                lblEdad,
                txtEdad,
                lblJuego,
                cmbJuego,
                lblGenero,
                listaGeneros,
                btnRegistrar,
                btnLimpiarEncuesta
        );

        panelEncuesta.setPadding(new Insets(15));

        panelEncuesta.setStyle(
                "-fx-border-color: #3498db;" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 10;"
        );

        panelEncuesta.setPrefWidth(350);

        // panel calculadora

        VBox panelCalculo = new VBox(10);

        panelCalculo.getChildren().addAll(
                lblNumero1,
                txtNumero1,
                lblNumero2,
                txtNumero2,
                lblOperacion,
                cmbOperacion,
                btnCalcular,
                btnLimpiarCalculo
        );

        panelCalculo.setPadding(new Insets(15));

        panelCalculo.setStyle(
                "-fx-border-color: #2ecc71;" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 10;"
        );

        panelCalculo.setPrefWidth(350);

        // contenedor principal

        HBox contenido = new HBox(20);

        contenido.getChildren().addAll(
                panelEncuesta,
                panelCalculo
        );

        VBox root = new VBox(20);

        root.setPadding(new Insets(20));

        root.getChildren().addAll(
                titulo,
                contenido,
                lblResultado
        );

        // Registrar

        btnRegistrar.setOnAction(e -> {

            String nombre = txtNombre.getText();
            String edad = txtEdad.getText();

            String juego = cmbJuego.getValue();

            if (juego == null) {
                juego = "No seleccionado";
            }

            String genero =
                    listaGeneros.getSelectionModel().getSelectedItem();

            if (genero == null) {
                genero = "No seleccionado";
            }

            lblResultado.setText(
                    "Jugador: " + nombre +
                            "\nEdad: " + edad +
                            "\nJuego: " + juego +
                            "\nGénero: " + genero
            );
        });

        // Limpiar encuesta

        btnLimpiarEncuesta.setOnAction(e -> {

            txtNombre.clear();

            txtEdad.clear();

            cmbJuego.setValue(null);

            listaGeneros.getSelectionModel().clearSelection();

            lblResultado.setText("Resultado:");
        });

        // Calcular

        btnCalcular.setOnAction(e -> {

            try {

                double numero1 =
                        Double.parseDouble(txtNumero1.getText());

                double numero2 =
                        Double.parseDouble(txtNumero2.getText());

                String operacion =
                        cmbOperacion.getValue();

                if (operacion == null) {
                    lblResultado.setText("Seleccione una operación");
                    return;
                }

                double resultado = 0;

                if (operacion.equals("Suma")) {
                    resultado = numero1 + numero2;
                }

                if (operacion.equals("Resta")) {
                    resultado = numero1 - numero2;
                }

                if (operacion.equals("Multiplicación")) {
                    resultado = numero1 * numero2;
                }

                if (operacion.equals("División")) {

                    if (numero2 == 0) {

                        lblResultado.setText(
                                "No se puede dividir por cero"
                        );

                        return;
                    }

                    resultado = numero1 / numero2;
                }

                lblResultado.setText(
                        "Resultado: " +
                                String.format("%.2f", resultado)
                );

            } catch (NumberFormatException ex) {

                lblResultado.setText(
                        "Ingrese números válidos"
                );
            }
        });

        // Limpiar calculos

        btnLimpiarCalculo.setOnAction(e -> {

            txtNumero1.clear();

            txtNumero2.clear();

            cmbOperacion.setValue(null);

            lblResultado.setText("Resultado:");
        });

        Scene scene = new Scene(root, 850, 550);

        stage.setTitle("Formulario Gamer");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
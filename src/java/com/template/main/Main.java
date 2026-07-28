package com.template.main;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class Main extends Application
{
    @Override
    public void start(Stage primaryStage) throws Exception {
        URL fxmlLocation = getClass().getResource("/com.template/main.fxml");

        if (fxmlLocation == null) {
            fxmlLocation = getClass().getResource("/com/template/main.fxml");
        }

        if (fxmlLocation == null) {
            fxmlLocation = getClass().getResource("main.fxml");
        }

        if (fxmlLocation == null) {
            throw new RuntimeException("Não foi possível encontrar o arquivo main.fxml! Verifique o caminho na pasta resources.");
        }

        Parent root = FXMLLoader.load(fxmlLocation);

        primaryStage.setTitle("Sistema de Gestão de Materiais Escolares");
        primaryStage.setScene(new Scene(root, 800, 520));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

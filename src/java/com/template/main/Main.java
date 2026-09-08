package com.template.main;

import com.template.controller.MainController;
import com.template.validator.IMaterialEscolarValidator;
import com.template.validator.MaterialEscolarValidator;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        IMaterialEscolarValidator mValidador = new MaterialEscolarValidator();

        FXMLLoader loader = new FXMLLoader(Main.class.getResource("/com/template/main.fxml"));

        loader.setControllerFactory(controllerClass -> {
            if (controllerClass == MainController.class) {
                return new MainController(mValidador);
            }
            try {
                return controllerClass.getDeclaredConstructor().newInstance();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        Parent root = loader.load();
        Scene scene = new Scene(root, 800, 520);

        stage.setTitle("Sistema de Gestão de Materiais Escolares");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
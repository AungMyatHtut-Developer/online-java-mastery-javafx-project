package com.soft.demo.onlinejavaclassjavafxproject.common;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.stage.Stage;

import java.io.IOException;

public class CommonUtil {

    private static Stage primaryStage;
    public static final String FXML_VIEW_PATH = "/com/soft/demo/onlinejavaclassjavafxproject/";

    public CommonUtil(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    public static Parent loadFXMLLayout(String fxml){
        FXMLLoader fxmlLoader = new FXMLLoader(CommonUtil.class.getResource(FXML_VIEW_PATH + fxml));
        try {
            return fxmlLoader.load();
        } catch (IOException e) {
            System.out.println("Error Occurred while loading fxml view : " + e.getMessage());
            throw new RuntimeException(e);
        }

    }
}

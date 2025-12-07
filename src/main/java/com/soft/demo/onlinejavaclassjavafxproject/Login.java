package com.soft.demo.onlinejavaclassjavafxproject;

import com.soft.demo.onlinejavaclassjavafxproject.common.CommonUtil;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.InputStream;

public class Login extends Application {

    //Login Page
    //CommonUtil
    //DB Config (JDBC Template)
    //Student List
    //Student create, edit, delete
    //logout

    @Override
    public void start(Stage stage) throws IOException {
        initStage(stage);

        CommonUtil.getPrimaryStage().getIcons().add(createApplicationIconImage());
        CommonUtil.getPrimaryStage().setTitle("STS Management System!");
        CommonUtil.getPrimaryStage().setScene(new Scene(CommonUtil.loadFXMLLayout("login-view.fxml")));
        CommonUtil.getPrimaryStage().setResizable(false);
        CommonUtil.getPrimaryStage().show();
    }

    public void initStage(Stage stage) {
        stage = new Stage();
        new CommonUtil(stage);
    }

    public Image createApplicationIconImage() {
        InputStream imageStream = getClass().getResourceAsStream("/images/logo.png");
        Image image = new Image(imageStream);
        return image;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
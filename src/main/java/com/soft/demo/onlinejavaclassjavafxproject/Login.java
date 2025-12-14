package com.soft.demo.onlinejavaclassjavafxproject;

import com.soft.demo.onlinejavaclassjavafxproject.common.CommonUtil;
import com.soft.demo.onlinejavaclassjavafxproject.security.AESDemo;
import com.soft.demo.onlinejavaclassjavafxproject.security.SecurityUtil;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import javax.crypto.SecretKey;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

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

        try{
           SecretKey secretKey =  AESDemo.generateAESKey(256);
           byte[] secretKeys = secretKey.getEncoded();
           System.out.println(Arrays.toString(secretKeys));

           String originalText = "My Testing Data. And another String for AES Testing.";
           String encryptedData = AESDemo.encryptAES(originalText, secretKey);
           System.out.println("Encrypted Data : " + encryptedData);

           String decryptedData = AESDemo.decryptAES(encryptedData, secretKey);
           System.out.println("Decrypted Data : " + decryptedData);

            System.out.println("Hashing......");
            String hashedPassword = SecurityUtil.encodePassword("0000");
            System.out.println("Hashed Password : " + hashedPassword);
            Boolean status = SecurityUtil.verifyPassword("0000", hashedPassword);
            System.out.println("Is Password Correct : "+ status);

        }catch (Exception e){
            e.printStackTrace();
        }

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
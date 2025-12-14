package com.soft.demo.onlinejavaclassjavafxproject.controller;

import com.soft.demo.onlinejavaclassjavafxproject.common.CommonUtil;
import com.soft.demo.onlinejavaclassjavafxproject.dao.StudentDao;
import com.soft.demo.onlinejavaclassjavafxproject.dao.UserDao;
import com.soft.demo.onlinejavaclassjavafxproject.db.DBConfig;
import com.soft.demo.onlinejavaclassjavafxproject.entity.Student;
import com.soft.demo.onlinejavaclassjavafxproject.entity.User;
import com.soft.demo.onlinejavaclassjavafxproject.security.SecurityUtil;
import com.soft.demo.onlinejavaclassjavafxproject.security.SessionManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import java.awt.image.DataBuffer;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class LoginController {

    @FXML
    private Button loginButton;

    @FXML
    private Label messageLabel;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField usernameField;

    private StudentDao studentDao = new StudentDao();
    private UserDao userDao = new UserDao();

    @FXML
    void loginButtonClicked(ActionEvent event) {
        String username = usernameField.getText();
        String password = passwordField.getText();

        User user  = userDao.getUserByUserName(username);
        if (user == null) {
            messageLabel.setText("Username or Password is incorrect!");
        }else{
            Boolean status = SecurityUtil.verifyPassword(password, user.getPassword());
            if (status) {
                messageLabel.setText("Login Successful!");
                SessionManager.setLoggedInUser("admin");
                CommonUtil.getPrimaryStage().setScene(new Scene(CommonUtil.loadFXMLLayout("home-view.fxml")));
            }else{
                messageLabel.setText("Username or Password is incorrect!");
            }
        }

    }
}
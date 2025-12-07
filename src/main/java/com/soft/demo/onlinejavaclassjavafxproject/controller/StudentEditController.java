package com.soft.demo.onlinejavaclassjavafxproject.controller;

import com.soft.demo.onlinejavaclassjavafxproject.dao.StudentDao;
import com.soft.demo.onlinejavaclassjavafxproject.entity.Student;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.time.LocalDateTime;



public class StudentEditController {

    @FXML
    private TextField nameTextField;

    @FXML
    private TextField addressTextField;

    @FXML
    private TextField ageTextField;

    @FXML
    private Button cancelBtn;

    @FXML
    private Button saveBtn;

    private int studentId;


    private StudentDao studentDao = new StudentDao();

    @FXML
    void cancelBtnOnClicked(ActionEvent event) {
        ((Stage) saveBtn.getScene().getWindow()).close();
    }

    @FXML
    void saveBtnOnClicked(ActionEvent event) {
        String name =  nameTextField.getText();
        String address = addressTextField.getText();
        int age = Integer.parseInt(ageTextField.getText());
        int id = studentId;
        Student student = new Student(name,age,address, LocalDateTime.now());
        student.setId(id);
        studentDao.update(student);
        ((Stage) saveBtn.getScene().getWindow()).close();
    }


    public void parseStudentObj(Student student) {
        nameTextField.setText(student.getName());
        addressTextField.setText(student.getAddress());
        ageTextField.setText(String.valueOf(student.getAge()));
        studentId  = student.getId();
    }
}

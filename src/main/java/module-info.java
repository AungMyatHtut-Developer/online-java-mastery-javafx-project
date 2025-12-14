module com.soft.demo.onlinejavaclassjavafxproject {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires spring.jdbc;
    requires com.zaxxer.hikari;
    requires static lombok;
    requires java.sql;
    requires spring.beans;
    requires spring.security.crypto;

    opens com.soft.demo.onlinejavaclassjavafxproject to javafx.fxml;
    exports com.soft.demo.onlinejavaclassjavafxproject;
    exports com.soft.demo.onlinejavaclassjavafxproject.controller;
    exports com.soft.demo.onlinejavaclassjavafxproject.entity;
    opens com.soft.demo.onlinejavaclassjavafxproject.controller to javafx.fxml;
    opens com.soft.demo.onlinejavaclassjavafxproject.entity to javafx.fxml;
}
package com.soft.demo.onlinejavaclassjavafxproject.controller;

import com.soft.demo.onlinejavaclassjavafxproject.common.CommonUtil;
import com.soft.demo.onlinejavaclassjavafxproject.dao.StudentDao;
import com.soft.demo.onlinejavaclassjavafxproject.entity.Student;
import com.soft.demo.onlinejavaclassjavafxproject.security.SessionManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class HomeController implements Initializable {


    @FXML
    private TableColumn<String, String> noColumn;
    @FXML
    private TableColumn<Student, String> nameColumn;
    @FXML
    private TableColumn<Student, Integer> ageColumn;
    @FXML
    private TableColumn<Student, String> addressColumn;
    @FXML
    private TableColumn<Student, Void> actionColumn;
    @FXML
    private TableView<Student> studentTableView;
    @FXML
    private VBox tableParentView;

    @FXML
    private Button createNewStudentBtn;

    @FXML
    private Button studentMenuBtn;
    @FXML
    private Button teacherMenuBtn;

    private StudentDao studentDao = new StudentDao();


    @FXML
    void createNewStudentBtnOnClicked(ActionEvent event) {
        Parent parent = CommonUtil.loadFXMLLayout("create-student-view.fxml");

        Stage stage = new Stage();
        stage.setScene(new Scene(parent));
        stage.setTitle("Create New Student");
        stage.setResizable(false);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();

        loadStudents();
    }

    @FXML
    void studentMenuBtnOnClicked(ActionEvent event) {

    }

    @FXML
    void teacherBtnOnClicked(ActionEvent event) {

    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
//        System.out.println(SessionManager.getLoggedInUser());

        noColumn.setCellFactory(col -> new TableCell<>(){
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if(empty || getIndex() >= studentTableView.getItems().size()){
                    setText(null);
                }else{
                    setText(String.valueOf(getIndex() + 1));
                }
            }
        });

        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        ageColumn.setCellValueFactory(new PropertyValueFactory<>("age"));
        addressColumn.setCellValueFactory(new PropertyValueFactory<>("address"));

        actionColumn.setCellFactory(col -> new TableCell<>(){

            Button editButon = new Button("Edit");
            Button deleteButon = new Button("Delete");
            HBox hBox = new HBox(20, editButon, deleteButon);

            {
                editButon.setOnAction((event) -> {
                    Student student = getTableView().getItems().get(getIndex());
                    try {
                        showEditPanel(student);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
//                    System.out.println("Edit Student : " + student);
                });

                deleteButon.setOnAction((event) -> {
                    Student student = getTableView().getItems().get(getIndex());
                    System.out.println("Delete Student : " + student);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);

                if(empty){
                    setGraphic(null);
                }else{
                    setGraphic(hBox);
                }
            }
        });

        loadStudents();
    }

    public void loadStudents() {
        List<Student> studentList = studentDao.getAllStudents();
        ObservableList<Student> studentObservableList = FXCollections.observableList(studentList);
        studentTableView.setItems(studentObservableList);
    }

    private void showEditPanel(Student student) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/soft/demo/onlinejavaclassjavafxproject/edit-student-view.fxml"));
        Parent parent = loader.load();
        StudentEditController studentEditController = loader.getController();
        studentEditController.parseStudentObj(student);

        Stage stage = new Stage();
        stage.setScene(new Scene(parent));
        stage.setTitle("Edit Student");
        stage.setResizable(false);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();

        loadStudents();
    }

}

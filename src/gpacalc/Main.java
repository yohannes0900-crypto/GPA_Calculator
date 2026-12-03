/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gpacalc;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author John
 */
public class Main extends Application {
    private GPACalculation calculator=new GPACalculation();
    private ObservableList<Course> tableData=FXCollections.observableArrayList();
    
    private Label totalCreditsLabel=new Label("Total Credits: 0");
    private Label gpaLabel=new Label("Semester GPA: 0.00");
    private Label statusLabel=new Label("");
    @Override
    public void start(Stage primaryStage){
        TextField nameField=new TextField();
        nameField.setPromptText("e.g OOP JAVA");
        
        TextField creditField=new TextField();
        creditField.setPromptText("Credits");
        creditField.setPrefWidth(80);
        
        ComboBox<String> gradeBox=new ComboBox<>();
        gradeBox.getItems().addAll("A+","A", "A-", "B+", "B", 
                "B-", "C+", "C","C-", "D"," F" );
        gradeBox.setPromptText("Grades");
        
        Button addButton =new Button("Add Course");
        
        HBox inputRow=new HBox(nameField, creditField, gradeBox, addButton);
        inputRow.setAlignment(Pos.CENTER_LEFT);
        
        TableView<Course> table=new TableView<>(tableData);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        TableColumn<Course,String> nameCol=new TableColumn<>("Course Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("Course Name"));
        
        TableColumn<Course ,String> creditCol=new TableColumn<>("Credit Hour");
        creditCol.setCellValueFactory(new PropertyValueFactory<>("Credit Hour"));
        
        TableColumn<Course, String> gradeCol=new TableColumn<>("Letter Grade");
        gradeCol.setCellValueFactory(new PropertyValueFactory<>("Letter Grade"));
        
        table.getColumns().addAll(nameCol, creditCol, gradeCol);
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        VBox root = new VBox(15, inputRow, statusLabel );
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 600, 420);
        primaryStage.setTitle("Semester GPA Calculator");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
   
    public static void main(String[] args) {
        launch(args);
    }
    
}

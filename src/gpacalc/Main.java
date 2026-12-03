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
        TableColumn<Course,String> nameCol=new TableColumn<>("courseName");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("courseName"));
        
        TableColumn<Course ,String> creditCol=new TableColumn<>("creditHour");
        creditCol.setCellValueFactory(new PropertyValueFactory<>("creditHour"));
        
        TableColumn<Course, String> gradeCol=new TableColumn<>("letterGrade");
        gradeCol.setCellValueFactory(new PropertyValueFactory<>("lSetterGrade"));
        
        table.getColumns().addAll(nameCol, creditCol, gradeCol);
        
        Button removeButton=new Button("Remove selected");
        statusLabel.setStyle("-fx-text-fill: red");
        HBox resultRow=new HBox(20,removeButton, totalCreditsLabel,gpaLabel);
        resultRow.setAlignment(Pos.CENTER_LEFT);
        
        addButton.setOnAction(e ->{
            String name=nameField.getText().trim();
            String creditText=creditField.getText().trim();
            String grade=gradeBox.getValue();
            if(name.isEmpty() || creditText.isEmpty() || grade==null){
                statusLabel.setText("Please fill in  course name, credit, grade. ");
                        return;
            }
            try {
                int credits=Integer.parseInt(creditText);
                if(credits <=0){
                    statusLabel.setText("credit hours must be greater thann0");
                    return;
                }
                Course newCourse=new Course(name, credits, grade);
                calculator.addCourse(newCourse);
                tableData.add(newCourse);
                
                updateSummary();
                statusLabel.setText("");
                nameField.clear();
                creditField.clear();
                gradeBox.setValue(null);
            
        }
            catch(NumberFormatException ex){
                statusLabel.setText("Credits must be valid whole numer");
            }
        });
        
        removeButton.setOnAction(e ->{
            Course selected=table.getSelectionModel().getSelectedItem();
            if(selected != null){
                calculator.removeCourse(selected);
                tableData.remove(selected);
                updateSummary();
            }
        });
        
   
        VBox root = new VBox(15, inputRow, statusLabel,table,
        resultRow );
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 600, 420);
        primaryStage.setTitle("Semester GPA Calculator");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    private void updateSummary() {
        totalCreditsLabel.setText("Total Credits: " + calculator.getTotalCredits());
        gpaLabel.setText(String.format("Semester GPA: %.2f", calculator.Clacul()));
    }
   
    public static void main(String[] args) {
        launch(args);
    }
    
}

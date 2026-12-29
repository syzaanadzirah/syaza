/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hostelmaintenancesystem;

/**
 *
 * @author Syaza
 */
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class StudentComplaintApp extends Application {

    @Override
    public void start(Stage primaryStage) {

        StudentComplaintController controller =
            new StudentComplaintController();

        Scene scene = new Scene(controller.buildUI(), 850, 780);

        primaryStage.setTitle("Student Complaint Form - IIUM");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(750);
        primaryStage.setMinHeight(700);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

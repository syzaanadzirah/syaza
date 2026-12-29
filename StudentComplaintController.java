/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hostelmaintenancesystem;

/**
 *
 * @author Syaza
 */
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.time.LocalDate;
import java.util.UUID;

public class StudentComplaintController {

    private TextField matricNumberField;
    private TextField studentNameField;
    private TextField emailField;
    private TextField roomField;
    private TextField contactField;

    private ComboBox<String> mahallahBox;
    private ComboBox<String> categoryBox;

    private TextArea descriptionArea;

    private final String GREEN = "#176B55";
    private final String LIGHT_GREEN = "#E8F3EF";

    public Parent buildUI() {

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #F4F7F5;");

        // Header
        VBox header = new VBox(5);
        header.setPadding(new Insets(20, 30, 20, 30));
        header.setStyle("-fx-background-color: " + GREEN + ";");

        Label title = new Label("HOSTEL MAINTENANCE SYSTEM");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 21));
        title.setTextFill(Color.WHITE);

        Label subtitle = new Label("Student Complaint Form");
        subtitle.setFont(Font.font("Arial", 13));
        subtitle.setTextFill(Color.WHITE);

        header.getChildren().addAll(title, subtitle);
        root.setTop(header);

        // Main Form
        VBox form = new VBox(18);
        form.setPadding(new Insets(25));
        form.setMaxWidth(750);
        form.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 12;" +
            "-fx-border-color: #E0E7E3;" +
            "-fx-border-radius: 12;"
        );

        // Student Information
        Label studentTitle = sectionTitle("Student Information");

        matricNumberField = createTextField("Enter matric number");
        studentNameField = createTextField("Enter full name");
        emailField = createTextField("Enter email address");
        roomField = createTextField("Enter room number");
        contactField = createTextField("Enter contact number");

        // Mahallah Selection
        mahallahBox = new ComboBox<>();
        mahallahBox.getItems().addAll(
            "Mahallah Hafsah",
            "Mahallah Asma",
            "Mahallah Asiah",
            "Mahallah Ali",
            "Mahallah Bilal",
            "Mahallah Aminah",
            "Mahallah Maryam",
            "Mahallah Ruqayyah",
            "Mahallah Farouq", 
            "Mahallah Siddiq"
        );

        mahallahBox.setPromptText("Select Mahallah");
        mahallahBox.setMaxWidth(Double.MAX_VALUE);
        styleComboBox(mahallahBox);

        // Student Information Grid
        GridPane studentGrid = new GridPane();
        studentGrid.setHgap(15);
        studentGrid.setVgap(12);

        addField(studentGrid, "Matric Number", matricNumberField, 0, 0);
        addField(studentGrid, "Student Name", studentNameField, 1, 0);
        addField(studentGrid, "Email Address", emailField, 0, 1);
        addField(studentGrid, "Contact Number", contactField, 1, 1);
        addField(studentGrid, "Mahallah", mahallahBox, 0, 2);
        addField(studentGrid, "Room Number", roomField, 1, 2);

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50);

        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50);

        studentGrid.getColumnConstraints().addAll(col1, col2);

        // Complaint Details
        Label complaintTitle = sectionTitle("Complaint Details");

        categoryBox = new ComboBox<>();
        categoryBox.getItems().addAll(
            "Electrical",
            "Plumbing",
            "Furniture",
            "Cleanliness",
            "Other"
        );

        categoryBox.setPromptText("Select complaint category");
        categoryBox.setMaxWidth(Double.MAX_VALUE);
        styleComboBox(categoryBox);

        descriptionArea = new TextArea();
        descriptionArea.setPromptText(
            "Describe your maintenance problem in detail..."
        );
        descriptionArea.setWrapText(true);
        descriptionArea.setPrefRowCount(4);

        Label dateLabel = new Label(
            "Date Submitted: " + LocalDate.now()
        );
        dateLabel.setFont(Font.font("Arial", 12));
        dateLabel.setTextFill(Color.GRAY);

        // Buttons
        Button submitButton = new Button("Submit Complaint");
        submitButton.setStyle(
            "-fx-background-color: " + GREEN + ";" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 12 25;" +
            "-fx-background-radius: 7;" +
            "-fx-cursor: hand;"
        );

        Button clearButton = new Button("Clear Form");
        clearButton.setStyle(
            "-fx-background-color: " + LIGHT_GREEN + ";" +
            "-fx-text-fill: " + GREEN + ";" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 12 25;" +
            "-fx-background-radius: 7;" +
            "-fx-cursor: hand;"
        );

        submitButton.setOnAction(e -> submitComplaint());
        clearButton.setOnAction(e -> clearForm());

        HBox buttonBox = new HBox(12);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        buttonBox.getChildren().addAll(clearButton, submitButton);

        // Add Components
        form.getChildren().addAll(
            studentTitle,
            studentGrid,
            new Separator(),
            complaintTitle,
            new Label("Complaint Category"),
            categoryBox,
            new Label("Complaint Description"),
            descriptionArea,
            dateLabel,
            buttonBox
        );

        VBox centerContainer = new VBox(form);
        centerContainer.setAlignment(Pos.TOP_CENTER);
        centerContainer.setPadding(new Insets(25));

        root.setCenter(centerContainer);

        // Footer
        Label footer = new Label(
            "International Islamic University Malaysia (IIUM)"
        );
        footer.setPadding(new Insets(12));
        footer.setTextFill(Color.GRAY);
        footer.setStyle("-fx-background-color: white;");

        root.setBottom(footer);

        return root;
    }

    // Section Title
    private Label sectionTitle(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 17));
        label.setTextFill(Color.web(GREEN));
        return label;
    }

    // Create TextField
    private TextField createTextField(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setPrefHeight(36);
        return field;
    }

    // Style ComboBox
    private void styleComboBox(ComboBox<String> box) {
        box.setPrefHeight(36);
    }

    // Add Form Field
    private void addField(
        GridPane grid,
        String labelText,
        Control control,
        int column,
        int row
    ) {
        VBox fieldBox = new VBox(5);

        Label label = new Label(labelText);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 12));

        fieldBox.getChildren().addAll(label, control);
        grid.add(fieldBox, column, row);
    }

    // Submit Complaint
    private void submitComplaint() {

        if (matricNumberField.getText().trim().isEmpty()
            || studentNameField.getText().trim().isEmpty()
            || emailField.getText().trim().isEmpty()
            || roomField.getText().trim().isEmpty()
            || contactField.getText().trim().isEmpty()
            || mahallahBox.getValue() == null
            || categoryBox.getValue() == null
            || descriptionArea.getText().trim().isEmpty()) {

            showAlert(
                Alert.AlertType.WARNING,
                "Incomplete Form",
                "Please complete all fields before submitting."
            );

            return;
        }

        String complaintID = "CMP-" +
            UUID.randomUUID().toString()
                .substring(0, 8).toUpperCase();

        // Create Complaint Object
        Complaint complaint = new Complaint(
            complaintID,
            descriptionArea.getText().trim(),
            LocalDate.now(),
            "Submitted",
            categoryBox.getValue(),
            matricNumberField.getText().trim(),
            studentNameField.getText().trim(),
            emailField.getText().trim(),
            roomField.getText().trim(),
            contactField.getText().trim(),
            mahallahBox.getValue()
        );

        showAlert(
            Alert.AlertType.INFORMATION,
            "Complaint Submitted Successfully",
            "Your complaint has been submitted!\n\n"
            + "Complaint ID: " + complaint.getComplaintId() + "\n"
            + "Category: " + complaint.getCategory() + "\n"
            + "Status: " + complaint.getStatus()
        );

        clearForm();
    }

    // Clear Form
    private void clearForm() {

        matricNumberField.clear();
        studentNameField.clear();
        emailField.clear();
        roomField.clear();
        contactField.clear();

        mahallahBox.setValue(null);
        categoryBox.setValue(null);

        descriptionArea.clear();
    }

    // Alert Message
    private void showAlert(
        Alert.AlertType type,
        String title,
        String message
    ) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hostelmaintenancesystem;

/**
 *
 * @author Syaza
 */
import java.time.LocalDate;

public class Complaint {

    private String complaintId;
    private String description;
    private LocalDate complaintDate;
    private String status;
    private String category;
    private String matricNumber;
    private String studentName;
    private String email;
    private String roomNumber;
    private String contactNumber;
    private String mahallahName;

    public Complaint(
        String complaintId,
        String description,
        LocalDate complaintDate,
        String status,
        String category,
        String matricNumber,
        String studentName,
        String email,
        String roomNumber,
        String contactNumber,
        String mahallahName
    ) {
        this.complaintId = complaintId;
        this.description = description;
        this.complaintDate = complaintDate;
        this.status = status;
        this.category = category;
        this.matricNumber = matricNumber;
        this.studentName = studentName;
        this.email = email;
        this.roomNumber = roomNumber;
        this.contactNumber = contactNumber;
        this.mahallahName = mahallahName;
    }

    public String getComplaintId() {
        return complaintId;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getComplaintDate() {
        return complaintDate;
    }

    public String getStatus() {
        return status;
    }

    public String getCategory() {
        return category;
    }

    public String getMatricNumber() {
        return matricNumber;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getEmail() {
        return email;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getMahallahName() {
        return mahallahName;
    }

    public void updateStatus(String status) {
        this.status = status;
    }
}

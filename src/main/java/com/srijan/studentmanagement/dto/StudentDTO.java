package com.srijan.studentmanagement.dto;

public class StudentDTO {

    private String studentName;
    private String email;

    public StudentDTO() {

    }

    public StudentDTO(String studentName, String email) {
        this.studentName = studentName;
        this.email = email;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

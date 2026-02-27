package com.streamapi.studentmanagement;

public class Student {
    private String studentName;
    private String department;
    private int year;
    private float percentage;



    public Student(String studentName, String department, int year, float percentage){
        this.studentName=studentName;
        this.department=department;
        this.year=year;
        this.percentage=percentage;

    }
    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public int getYear() {
        return year;
    }

    public float getPercentage() {
        return percentage;
    }

    public String toString(){
        return studentName+":"+percentage;
    }


}

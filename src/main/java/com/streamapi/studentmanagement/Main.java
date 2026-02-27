package com.streamapi.studentmanagement;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Student> studentsList= new ArrayList<>();
        studentsList.add(new Student("Jeya Sree","CSE",4,8.2f));
        studentsList.add(new Student("Isani","CSE",3,9.8f));
        studentsList.add(new Student("Keatharni","CSE",2,7.9f));
        studentsList.add(new Student("Jinu","CSE",1,8.0f));
        studentsList.add(new Student("Pricilla","CSE",4,9.0f));

        studentsList.add(new Student("Sruthy","ECE",2,6.8f));
        studentsList.add(new Student("Pravin","ECE",4,8.5f));
        studentsList.add(new Student("Vinith","ECE",1,8.1f));
        studentsList.add(new Student("Praveena","ECE",3,8.0f));
        studentsList.add(new Student("Kanisha","ECE",4,9.2f));

        studentsList.add(new Student("Priyanka","EEE",2,8.6f));
        studentsList.add(new Student("Bala","EEE",4,9.5f));
        studentsList.add(new Student("Vishnu","EEE",1,5.0f));
        studentsList.add(new Student("Sree","EEE",4,6.2f));
        studentsList.add(new Student("Reshma","EEE",3,8.2f));



        Map<String,Optional<Student>> departmentTopper=studentsList.stream()
                .collect(Collectors.groupingBy(Student::getDepartment
                        ,Collectors.maxBy(Comparator.comparing(Student::getPercentage))));


        System.out.println(departmentTopper);






    }
}

package com.student.service;

import java.util.HashSet;

import com.student.model.Student;

public class HashSetService {
	
	public HashSet<Student> createSet() {

        HashSet<Student> set = new HashSet<>();

        set.add(new Student(1, "Swathi", "Java"));
        set.add(new Student(2, "Ravi", "Python"));
        set.add(new Student(3, "Anjali", "C++"));
        set.add(new Student(1, "Duplicate", "Java")); // will not be added

        return set;
    }

    public void display(HashSet<Student> set) {
        System.out.println("\n--- HashSet ---");
        for (Student s : set) {
            System.out.println(s);
        }
    }

}

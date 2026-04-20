package com.student.service;

import java.util.LinkedHashSet;

import com.student.model.Student;

public class LinkedHashSetService {
	
	public LinkedHashSet<Student> createSet() {

        LinkedHashSet<Student> set = new LinkedHashSet<>();

        set.add(new Student(1, "Swathi", "Java"));
        set.add(new Student(2, "Ravi", "Python"));
        set.add(new Student(3, "Anjali", "C++"));
        set.add(new Student(2, "Duplicate", "Python")); // ignored

        return set;
    }

    public void display(LinkedHashSet<Student> set) {
        System.out.println("\n--- LinkedHashSet ---");
        for (Student s : set) {
            System.out.println(s);
        }
    }

}

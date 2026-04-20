package com.student.service;

import java.util.ArrayList;

import com.student.model.Student;

public class ArrayListService {
	 public ArrayList<Student> createList() {
	        ArrayList<Student> list = new ArrayList<>();

	        list.add(new Student(1, "Swathi", "Java"));
	        list.add(new Student(2, "Ravi", "Python"));
	        list.add(new Student(3, "Anjali", "C++"));
	        list.add(new Student(4, "Kiran", "JavaScript"));
	        list.add(new Student(5, "Meena", "SQL"));

	        return list;
	    }

	    public void display(ArrayList<Student> list) {
	        System.out.println("\n--- ArrayList ---");
	        for (Student s : list) {
	            System.out.println(s);
	        }
	    }

}

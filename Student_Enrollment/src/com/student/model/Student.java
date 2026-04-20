	package com.student.model;

	import java.util.Objects;

	public class Student {
	    private int id;
	    private String name;
	    private String course;

	    
	    public Student(int id, String name, String course) {
	        this.id = id;
	        this.name = name;
	        this.course = course;
	    }

	    
	    public int getId() {
	        return id;
	    }

	  
	    public String toString() {
	        return "ID: " + id + ", Name: " + name + ", Course: " + course;
	    }

	   
	    public boolean equals(Object o) {
	        if (this == o) return true;
	        if (!(o instanceof Student)) return false;
	        Student s = (Student) o;
	        return id == s.id;
	    }

	   
	    public int hashCode() {
	        return Objects.hash(id);
	    }
	}


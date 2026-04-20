package com.student.main;

import java.util.ArrayList;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;

import com.student.model.Student;
import com.student.service.*;

public class MainApp {

    public static void main(String[] args) {

       
        ArrayListService arrayService = new ArrayListService();
        ArrayList<Student> list = arrayService.createList();
        arrayService.display(list);

        
        DuplicateService duplicateService = new DuplicateService();
        duplicateService.addStudent(list, new Student(1, "Duplicate", "Java"));
        duplicateService.addStudent(list, new Student(6, "NewStudent", "AI"));

        LinkedListService linkedService = new LinkedListService();
        LinkedList<Student> linkedList = linkedService.convert(list);
        linkedService.display(linkedList);

     
        HashSetService hashService = new HashSetService();
        HashSet<Student> hashSet = hashService.createSet();
        hashService.display(hashSet);

      
        LinkedHashSetService linkedHashService = new LinkedHashSetService();
        LinkedHashSet<Student> linkedHashSet = linkedHashService.createSet();
        linkedHashService.display(linkedHashSet);

    
        IteratorService iteratorService = new IteratorService();
        iteratorService.traverse(hashSet);
    }
}


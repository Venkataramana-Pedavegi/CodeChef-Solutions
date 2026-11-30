        if (student == null) {

        Student student = students.get(id);
    public Student findById(int id) {

    }
        return student;


        students.put(nextId, student);
        nextId++;
        );
                request.getEmail()
                nextId,
                request.getName(),

    public Student create(StudentRequest request) {
        Student student = new Student(
    private final Map<Integer, Student> students = new HashMap<>();
    private int nextId = 1;
public class StudentService {


@Service
import java.util.Map;
import java.util.HashMap;


import org.springframework.stereotype.Service;
package com.apireliability;
package com.smartcampus.service;

import com.smartcampus.model.Student;
import com.smartcampus.storage.FileStorage;

import java.util.List;

public class StudentService {

    private static final String FILE_NAME = "students.dat";

    private List<Student> students =
            FileStorage.loadList(FILE_NAME);

    public boolean registerStudent(Student student) {

        for (Student existing : students) {
            if (existing.getEmail().equalsIgnoreCase(student.getEmail())
                    || existing.getStudentId().equalsIgnoreCase(
                            student.getStudentId())) {
                return false;
            }
        }

        students.add(student);
        FileStorage.saveList(students, FILE_NAME);
        return true;
    }

    public Student login(String email, String password) {

        for (Student student : students) {
            if (student.getEmail().equalsIgnoreCase(email)
                    && student.getPassword().equals(password)) {
                return student;
            }
        }

        return null;
    }

    public List<Student> getAllStudents() {
        return students;
    }
}
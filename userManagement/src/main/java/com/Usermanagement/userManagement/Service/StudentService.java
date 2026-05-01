package com.Usermanagement.userManagement.Service;

import com.Usermanagement.userManagement.Entity.Student;
import com.Usermanagement.userManagement.Repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public Student getStudentById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void saveStudent(Student student) {
        repo.save(student); // add + update both
    }

    public void deleteStudent(Long id) {
        repo.deleteById(id);
    }
}
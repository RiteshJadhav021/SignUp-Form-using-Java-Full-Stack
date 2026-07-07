package com.signup.SignupForm.service;

import com.signup.SignupForm.entity.Student;
import com.signup.SignupForm.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SignupService {
    @Autowired
    private StudentRepo studentRepo;

    public Student addStudent(Student s){
        return studentRepo.save(s);
    }

    public List<Student> getAllStudents(){
        return this.studentRepo.findAll();
    }




}

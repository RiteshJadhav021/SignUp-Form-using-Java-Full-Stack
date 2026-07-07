package com.signup.SignupForm.controller;

import com.signup.SignupForm.entity.Student;
import com.signup.SignupForm.service.SignupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class SignupController {
    @Autowired
    private SignupService signupService;
    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student){
        return this.signupService.addStudent(student);

    }
    @GetMapping("/students")
    public List<Student> getAllStudents(){
        return this.signupService.getAllStudents();
    }


}

package com.backend.ApplicationDemo.controller;

import com.backend.ApplicationDemo.entity.Students;
import com.backend.ApplicationDemo.repository.StudentRepository;
import com.backend.ApplicationDemo.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
    @Autowired
    private StudentRepository repository;

    @Autowired
    private EmailService emailService;

    @GetMapping("/success")
    public String successPage(){
        return "success";
    }

    // REGISTER
    @PostMapping("/save")
    public Students createStudent(@RequestBody Students student){

        Students savedStudent = repository.save(student);

        // SEND EMAIL
        emailService.sendMail(
                student.getEmail(),
                student.getFirstName()
        );
        return savedStudent;
    }

    // LOGIN
    @PostMapping("/login")
    public String login(@RequestBody Students student){

        Students existingUser =
                repository.findByEmail(student.getEmail());
        if(existingUser != null &&
                existingUser.getPassword().equals(student.getPassword())){

            return "Login Success";
        }

        return "Invalid Email or Password";
    }
}

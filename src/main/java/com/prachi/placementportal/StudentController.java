package com.prachi.placementportal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @PostMapping("/register")
    public ResponseEntity<?> registerStudent(@RequestBody Student student) {
        if (studentRepository.findByEmail(student.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Email is already registered!"));
        }
        student.setQuizScore(0);
        Student savedStudent = studentRepository.save(student);
        return ResponseEntity.ok(Map.of("message", "Registration successful! Please login.", "student", savedStudent));
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginStudent(@RequestBody Map<String, String> loginData) {
        String email = loginData.get("email");
        String password = loginData.get("password");

        Optional<Student> studentOpt = studentRepository.findByEmail(email);
        if (studentOpt.isPresent() && studentOpt.get().getPassword().equals(password)) {
            return ResponseEntity.ok(Map.of("message", "Login successful!", "student", studentOpt.get()));
        }
        return ResponseEntity.status(401).body(Map.of("message", "Invalid email or password!"));
    }

    @PostMapping("/update-score")
    public ResponseEntity<?> updateQuizScore(@RequestBody Map<String, Object> payload) {
        String email = (String) payload.get("email");
        Integer score = Integer.parseInt(payload.get("score").toString());

        Optional<Student> studentOpt = studentRepository.findByEmail(email);
        if (studentOpt.isPresent()) {
            Student student = studentOpt.get();
            student.setQuizScore(score);
            studentRepository.save(student);
            return ResponseEntity.ok(Map.of("message", "Quiz score saved to database!", "student", student));
        }
        return ResponseEntity.badRequest().body(Map.of("message", "Student not found!"));
    }
}

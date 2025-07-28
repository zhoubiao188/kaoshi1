package com.example.sms.controller;

import com.example.sms.entity.Student;
import com.example.sms.entity.Score;
import com.example.sms.repository.StudentRepository;
import com.example.sms.repository.ScoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teacher")
public class TeacherController {
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private ScoreRepository scoreRepository;

    @PostMapping("/addStudent")
    public Student addStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    @PostMapping("/addScore")
    public Score addScore(@RequestBody Score score) {
        return scoreRepository.save(score);
    }

    @PutMapping("/updateScore/{id}")
    public Score updateScore(@PathVariable Long id, @RequestBody Score score) {
        Score s = scoreRepository.findById(id).orElse(null);
        if (s != null) {
            s.setScore(score.getScore());
            return scoreRepository.save(s);
        }
        return null;
    }

    @GetMapping("/students")
    public List<Student> getStudents() {
        return studentRepository.findAll();
    }
} 
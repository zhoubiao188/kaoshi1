package com.example.sms.controller;

import com.example.sms.entity.Score;
import com.example.sms.entity.Appeal;
import com.example.sms.repository.ScoreRepository;
import com.example.sms.repository.AppealRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    @Autowired
    private ScoreRepository scoreRepository;
    @Autowired
    private AppealRepository appealRepository;

    @GetMapping("/scores/{studentId}")
    public List<Score> getScores(@PathVariable Long studentId) {
        return scoreRepository.findByStudentId(studentId);
    }

    @PostMapping("/appeal")
    public Appeal appeal(@RequestBody Appeal appeal) {
        appeal.setStatus("pending");
        System.out.println("133.....");
        return appealRepository.save(appeal);
    }
} 
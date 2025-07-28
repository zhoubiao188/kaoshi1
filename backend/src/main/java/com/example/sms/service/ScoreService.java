package com.example.sms.service;

import com.example.sms.entity.Score;
import com.example.sms.repository.ScoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ScoreService {
    @Autowired
    private ScoreRepository scoreRepository;

    public Score addScore(Score score) {
        return scoreRepository.save(score);
    }
} 
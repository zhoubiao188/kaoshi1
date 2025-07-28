package com.example.sms.entity;

import lombok.Data;
import javax.persistence.*;

@Data
@Entity
public class Score {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long studentId;
    private String course;
    private Integer score;
} 
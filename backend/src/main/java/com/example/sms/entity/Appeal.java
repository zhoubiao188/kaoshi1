package com.example.sms.entity;

import lombok.Data;
import javax.persistence.*;

@Data
@Entity
public class Appeal {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long studentId;
    private String course;
    private String reason;
    private String status; // pending, resolved
} 
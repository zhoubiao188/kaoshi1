package com.example.sms.entity;

import lombok.Data;
import javax.persistence.*;

@Data
@Entity
public class Student {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String studentNo;
    private String name;
    private String password;
    private String department;
    private String major;
} 
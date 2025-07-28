package com.example.sms.service;

import com.example.sms.entity.Appeal;
import com.example.sms.repository.AppealRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AppealService {
    @Autowired
    private AppealRepository appealRepository;

    public Appeal submitAppeal(Appeal appeal) {
        appeal.setStatus("pending");
        return appealRepository.save(appeal);
    }
} 
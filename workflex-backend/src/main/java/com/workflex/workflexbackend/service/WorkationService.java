package com.workflex.workflexbackend.service;

import com.workflex.workflexbackend.model.Workation;
import com.workflex.workflexbackend.repository.CsvRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkationService {

    private final CsvRepository csvRepository;

    public WorkationService(CsvRepository csvRepository) {
        this.csvRepository = csvRepository;
    }

    public List<Workation> getAllWorkations() {
        return csvRepository.findAll();
    }
}
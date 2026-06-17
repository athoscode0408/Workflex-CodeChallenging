package com.workflex.workflexbackend.controller;

import com.workflex.workflexbackend.model.Workation;
import com.workflex.workflexbackend.service.WorkationService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

@RestController
@RequestMapping("/api/workations")
@CrossOrigin(origins = "*")
public class WorkationController {

    private final WorkationService workationService;

    public WorkationController(WorkationService workationService) {
        this.workationService = workationService;
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }

    @GetMapping
    public List<Workation> getWorkations(
            @RequestParam(required = false) String risk,
            @RequestParam(required = false) String sort) {

        Stream<Workation> stream =
                workationService.getAllWorkations().stream();

        // Filter by risk
        if (risk != null && !risk.isBlank()) {
            stream = stream.filter(
                    workation ->
                            workation.getRisk()
                                    .equalsIgnoreCase(risk)
            );
        }

        // Sort by working days descending
        if ("workingDays".equalsIgnoreCase(sort)) {
            stream = stream.sorted(
                    Comparator.comparing(
                            Workation::getWorkingDays
                    ).reversed()
            );
        }

        return stream.toList();
    }
}
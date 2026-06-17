package com.workflex.workflexbackend.model;

import lombok.Data;

@Data
public class Workation {

    private String workationId;
    private String employee;
    private String origin;
    private String destination;
    private String start;
    private String end;
    private Integer workingDays;
    private String risk;
}
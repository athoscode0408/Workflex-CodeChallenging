package com.workflex.workflexbackend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WorkationResponse {

    private String workationId;
    private String employee;
    private String origin;
    private String destination;
    private String start;
    private String end;
    private Integer workingDays;
    private String risk;
}
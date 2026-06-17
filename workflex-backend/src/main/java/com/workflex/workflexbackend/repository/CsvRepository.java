package com.workflex.workflexbackend.repository;

import com.workflex.workflexbackend.model.Workation;
import jakarta.annotation.PostConstruct;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Repository;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CsvRepository {

    private final List<Workation> workations = new ArrayList<>();

    @PostConstruct
    public void loadCsv() {

        try {

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            new ClassPathResource("workations.csv").getInputStream()
                    )
            );

            String line;

            // Skip header
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] columns = line.split(",");

                if (columns.length < 8) {
                    continue;
                }

                Workation workation = new Workation();

                workation.setWorkationId(columns[0].trim());
                workation.setEmployee(columns[1].trim());
                workation.setOrigin(columns[2].trim());
                workation.setDestination(columns[3].trim());
                workation.setStart(columns[4].trim());
                workation.setEnd(columns[5].trim());
                workation.setWorkingDays(
                        Integer.parseInt(columns[6].trim())
                );
                workation.setRisk(columns[7].trim());

                workations.add(workation);
            }

            reader.close();

        } catch (Exception ex) {
            throw new RuntimeException("Failed to load CSV file", ex);
        }
    }

    public List<Workation> findAll() {
        return workations;
    }
}
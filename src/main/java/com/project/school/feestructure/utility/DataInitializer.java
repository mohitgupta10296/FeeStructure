package com.project.school.feestructure.utility;

import com.project.school.feestructure.dto.FeeStructure;
import com.project.school.feestructure.repository.FeeStructureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private FeeStructureRepository repo;


    @Override
    public void run(String... args) {
        if (repo.count() == 0) {
            repo.save(new FeeStructure("F-ADMISSION", "Admission Fee", 5000));
            repo.save(new FeeStructure("F-TUITION", "Tuition Fee", 15000));
            repo.save(new FeeStructure("F-TRANSPORT", "Transport Fee", 3000));
            repo.save(new FeeStructure("F-HOSTEL", "Hostel Fee", 12000));
            repo.save(new FeeStructure("F-LAB", "Lab Fee", 2000));
            System.out.println("✅ Inserted dummy fee items into MongoDB");
        }
    }
}

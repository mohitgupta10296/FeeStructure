package com.project.school.feestructure.service;

import com.project.school.feestructure.dto.FeeStructure;
import com.project.school.feestructure.repository.FeeStructureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeeStructureServiceImpl implements FeeStructureService {

    @Autowired
    private FeeStructureRepository repo;


    @Override
    public List<FeeStructure> getAllItems() {
        return repo.findAll();
    }

    @Override
    public FeeStructure addFeeItem(FeeStructure item) {
        return repo.save(item);
    }
}

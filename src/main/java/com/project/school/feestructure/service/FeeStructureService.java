package com.project.school.feestructure.service;

import com.project.school.feestructure.dto.FeeStructure;

import java.util.List;

public interface FeeStructureService {

    List<FeeStructure> getAllItems();
    FeeStructure addFeeItem(FeeStructure item);
}

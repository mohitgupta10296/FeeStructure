package com.project.school.feestructure.repository;

import com.project.school.feestructure.dto.FeeStructure;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FeeStructureRepository extends MongoRepository<FeeStructure, String> {
}

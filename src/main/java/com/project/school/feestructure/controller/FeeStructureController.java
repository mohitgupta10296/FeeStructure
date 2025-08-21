package com.project.school.feestructure.controller;

import com.project.school.feestructure.dto.FeeStructure;
import com.project.school.feestructure.service.FeeStructureService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fee-items")
@Tag(name = "Fee Structure API", description = "Endpoints for managing fee structure items")
public class FeeStructureController {

    private static final Logger logger = LoggerFactory.getLogger(FeeStructureController.class);

    @Autowired
    private FeeStructureService service;

    @GetMapping
    @Operation(summary = "Fetch all fee structure items")
    public List<FeeStructure> all() {
        logger.info("Fetching all fee structure items");
        return service.getAllItems();
    }

    @PostMapping
    @Operation(summary = "Create a new fee structure item")
    public FeeStructure create(@RequestBody FeeStructure item) {
        logger.info("Creating new fee item: {}", item);
        return service.addFeeItem(item);
    }
}

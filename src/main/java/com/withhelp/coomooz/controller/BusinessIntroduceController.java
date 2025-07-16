package com.withhelp.coomooz.controller;

import com.withhelp.coomooz.data.dto.BusinessIntroduceDto;
import com.withhelp.coomooz.service.BusinessIntroduceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/business-introduces")
@RequiredArgsConstructor
public class BusinessIntroduceController {

    private final BusinessIntroduceService businessIntroduceService;

    @GetMapping("/{id}")
    public ResponseEntity<BusinessIntroduceDto> getBusinessIntroduce(@PathVariable Long id) {
        return ResponseEntity.ok(businessIntroduceService.getBusinessIntroduce(id));
    }

    @GetMapping
    public ResponseEntity<List<BusinessIntroduceDto>> getAllBusinessIntroduces() {
        return ResponseEntity.ok(businessIntroduceService.getAllBusinessIntroduces());
    }

    @PostMapping
    public ResponseEntity<BusinessIntroduceDto> createBusinessIntroduce(@RequestBody BusinessIntroduceDto businessIntroduceDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(businessIntroduceService.saveBusinessIntroduce(businessIntroduceDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BusinessIntroduceDto> updateBusinessIntroduce(@PathVariable Long id, @RequestBody BusinessIntroduceDto businessIntroduceDto) {
        return ResponseEntity.ok(businessIntroduceService.updateBusinessIntroduce(id, businessIntroduceDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBusinessIntroduce(@PathVariable Long id) {
        businessIntroduceService.deleteBusinessIntroduce(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/latest")
    public ResponseEntity<BusinessIntroduceDto> getLatestBusinessIntroduce() {
        BusinessIntroduceDto latestBusinessIntroduce = businessIntroduceService.getLatestBusinessIntroduce();
        return latestBusinessIntroduce != null ? new ResponseEntity<>(latestBusinessIntroduce, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}

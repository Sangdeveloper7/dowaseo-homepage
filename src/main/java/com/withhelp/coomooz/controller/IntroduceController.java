package com.withhelp.coomooz.controller;

import com.withhelp.coomooz.data.dto.IntroduceDto;
import com.withhelp.coomooz.service.IntroduceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/introduces")
@RequiredArgsConstructor
public class IntroduceController {

    private final IntroduceService introduceService;

    @GetMapping("/{id}")
    public ResponseEntity<IntroduceDto> getIntroduce(@PathVariable Long id) {
        return ResponseEntity.ok(introduceService.getIntroduce(id));
    }

    @GetMapping
    public ResponseEntity<List<IntroduceDto>> getAllIntroduces() {
        return ResponseEntity.ok(introduceService.getAllIntroduces());
    }

    @PostMapping
    public ResponseEntity<IntroduceDto> createIntroduce(@RequestBody IntroduceDto introduceDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(introduceService.saveIntroduce(introduceDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<IntroduceDto> updateIntroduce(@PathVariable Long id, @RequestBody IntroduceDto introduceDto) {
        return ResponseEntity.ok(introduceService.updateIntroduce(id, introduceDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIntroduce(@PathVariable Long id) {
        introduceService.deleteIntroduce(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/latest")
    public ResponseEntity<IntroduceDto> getLatestIntroduce() {
        IntroduceDto latestIntroduce = introduceService.getLatestIntroduce();
        return latestIntroduce != null ? new ResponseEntity<>(latestIntroduce, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}

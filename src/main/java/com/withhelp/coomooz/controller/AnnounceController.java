package com.withhelp.coomooz.controller;

import com.withhelp.coomooz.data.dto.AnnounceDto;
import com.withhelp.coomooz.service.AnnounceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/announces")
@RequiredArgsConstructor
public class AnnounceController {

    private final AnnounceService announceService;

    @GetMapping("/{id}")
    public ResponseEntity<AnnounceDto> getAnnounce(@PathVariable Long id) {
        return ResponseEntity.ok(announceService.getAnnounce(id));
    }

    @GetMapping
    public ResponseEntity<List<AnnounceDto>> getAllAnnounces() {
        return ResponseEntity.ok(announceService.getAllAnnounces());
    }

    @PostMapping
    public ResponseEntity<AnnounceDto> createAnnounce(@RequestBody AnnounceDto announceDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(announceService.saveAnnounce(announceDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AnnounceDto> updateAnnounce(@PathVariable Long id, @RequestBody AnnounceDto announceDto) {
        return ResponseEntity.ok(announceService.updateAnnounce(id, announceDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAnnounce(@PathVariable Long id) {
        announceService.deleteAnnounce(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/latest")
    public ResponseEntity<AnnounceDto> getLatestAnnounce() {
        AnnounceDto latestAnnounce = announceService.getLatestAnnounce();
        return latestAnnounce != null ? new ResponseEntity<>(latestAnnounce, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}

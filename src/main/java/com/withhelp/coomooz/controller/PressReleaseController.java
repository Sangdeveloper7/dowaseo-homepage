package com.withhelp.coomooz.controller;

import com.withhelp.coomooz.data.dto.PressReleaseDto;
import com.withhelp.coomooz.service.PressReleaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/press-releases")
public class PressReleaseController {

    private final PressReleaseService pressReleaseService;

    @Autowired
    public PressReleaseController(PressReleaseService pressReleaseService) {
        this.pressReleaseService = pressReleaseService;
    }

    @PostMapping
    public ResponseEntity<PressReleaseDto> createPressRelease(@RequestBody PressReleaseDto pressReleaseDto) {
        PressReleaseDto createdPressRelease = pressReleaseService.createPressRelease(pressReleaseDto);
        return new ResponseEntity<>(createdPressRelease, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PressReleaseDto> getPressRelease(@PathVariable Long id) {
        PressReleaseDto pressRelease = pressReleaseService.getPressRelease(id);
        return pressRelease != null ? new ResponseEntity<>(pressRelease, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping
    public ResponseEntity<List<PressReleaseDto>> getAllPressReleases() {
        List<PressReleaseDto> pressReleases = pressReleaseService.getVisiblePressReleases(); // visible이 true인 보도자료만 반환
        return new ResponseEntity<>(pressReleases, HttpStatus.OK);
    }

    @GetMapping("/admin/all")
    public ResponseEntity<List<PressReleaseDto>> getAllPressReleasesForAdmin() {
        List<PressReleaseDto> pressReleases = pressReleaseService.getAllPressReleases(); // 모든 보도자료 반환 (관리자용)
        return new ResponseEntity<>(pressReleases, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PressReleaseDto> updatePressRelease(@PathVariable Long id, @RequestBody PressReleaseDto pressReleaseDto) {
        PressReleaseDto updatedPressRelease = pressReleaseService.updatePressRelease(id, pressReleaseDto);
        return updatedPressRelease != null ? new ResponseEntity<>(updatedPressRelease, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePressRelease(@PathVariable Long id) {
        pressReleaseService.deletePressRelease(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{id}/view-count")
    public ResponseEntity<PressReleaseDto> incrementViewCount(@PathVariable Long id) {
        PressReleaseDto updatedPressRelease = pressReleaseService.incrementViewCount(id);
        return updatedPressRelease != null ? new ResponseEntity<>(updatedPressRelease, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/change/visible/{status}/{id}")
    public ResponseEntity<PressReleaseDto> changeReleaseVisibility(@PathVariable String status, @PathVariable Long id) {
        boolean visible = Boolean.parseBoolean(status);
        PressReleaseDto updatedRelease = pressReleaseService.updateReleaseVisibility(id, visible);
        return updatedRelease != null ? new ResponseEntity<>(updatedRelease, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}

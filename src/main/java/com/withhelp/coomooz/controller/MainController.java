package com.withhelp.coomooz.controller;

import com.withhelp.coomooz.data.dto.MainDto;
import com.withhelp.coomooz.service.MainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/main")
public class MainController {

    private final MainService mainService;

    @Autowired
    public MainController(MainService mainService) {
        this.mainService = mainService;
    }

    @PostMapping
    public ResponseEntity<MainDto> createMain(@RequestBody MainDto mainDto) {
        MainDto createdMain = mainService.createMain(mainDto);
        return new ResponseEntity<>(createdMain, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MainDto> getMain(@PathVariable Long id) {
        MainDto main = mainService.getMain(id);
        return main != null ? new ResponseEntity<>(main, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping
    public ResponseEntity<List<MainDto>> getAllMains() {
        List<MainDto> mains = mainService.getAllMains();
        return new ResponseEntity<>(mains, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MainDto> updateMain(@PathVariable Long id, @RequestBody MainDto mainDto) {
        MainDto updatedMain = mainService.updateMain(id, mainDto);
        return updatedMain != null ? new ResponseEntity<>(updatedMain, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMain(@PathVariable Long id) {
        mainService.deleteMain(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/latest")
    public ResponseEntity<MainDto> getLatestMainContent() {
        MainDto latestMain = mainService.getLatestMainContent();
        return latestMain != null ? new ResponseEntity<>(latestMain, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
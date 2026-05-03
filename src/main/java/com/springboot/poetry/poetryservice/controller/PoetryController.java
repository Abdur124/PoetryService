package com.springboot.poetry.poetryservice.controller;

import com.springboot.poetry.poetryservice.dtos.PoetryRequestDto;
import com.springboot.poetry.poetryservice.dtos.PoetryResponseDto;
import com.springboot.poetry.poetryservice.service.GeneratePoetry;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class PoetryController {

    private final GeneratePoetry generatePoetry;

    public PoetryController(GeneratePoetry generatePoetry) {
        this.generatePoetry = generatePoetry;
    }

    @PostMapping("/api/poem")
    public ResponseEntity<PoetryResponseDto> getPoetry(@RequestBody PoetryRequestDto poetryRequestDto) {

        PoetryResponseDto poetryResponseDto = generatePoetry.generatePoetryFromUserInput(poetryRequestDto);
        return ResponseEntity.ok(poetryResponseDto);
    }
}

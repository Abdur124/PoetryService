package com.springboot.poetry.poetryservice.service;

import com.springboot.poetry.poetryservice.dtos.PoetryRequestDto;
import com.springboot.poetry.poetryservice.dtos.PoetryResponseDto;

public interface GeneratePoetry {

    public PoetryResponseDto generatePoetryFromUserInput(PoetryRequestDto poetryRequestDto);
}

package com.springboot.poetry.poetryservice.dtos;

import java.util.List;

public class PoetryResponseDto {

    private String topic;
    private String style;
    private String language;
    private int lines;
    private List<String> poemLines;

    public PoetryResponseDto() {
    }

    public PoetryResponseDto(String topic, String style, String language, int lines, List<String> poemLines) {
        this.topic = topic;
        this.style = style;
        this.language = language;
        this.lines = lines;
        this.poemLines = poemLines;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getStyle() {
        return style;
    }

    public void setStyle(String style) {
        this.style = style;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public int getLines() {
        return lines;
    }

    public void setLines(int lines) {
        this.lines = lines;
    }

    public List<String> getPoemLines() {
        return poemLines;
    }

    public void setPoemLines(List<String> poemLines) {
        this.poemLines = poemLines;
    }
}

package com.springboot.poetry.poetryservice.service;

import com.springboot.poetry.poetryservice.dtos.PoetryRequestDto;
import com.springboot.poetry.poetryservice.dtos.PoetryResponseDto;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class GeneratePoetryImpl implements GeneratePoetry{

    private final ChatClient chatClient;

    public GeneratePoetryImpl(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @Override
    public PoetryResponseDto generatePoetryFromUserInput(PoetryRequestDto poetryRequestDto) {

        try {

            PromptTemplate template = new PromptTemplate("""
                    
                    Generate a poem response in JSON format with the following fields:
                            - topic
                            - style
                            - language
                            - lines
                            - poem
                    
                    Return ONLY valid JSON with fields:
                    topic, style, language, lines, poemLines
                    
                    Where:
                    - topic = {content}
                    - style = {style}
                    - language = {language}
                    - lines = {lines}
                    - poemLines = array of strings (each line separately)
                    
                    Constraints:
                    - poemLines must have exactly {lines} elements
                    """);

            Map<String, Object> paramMap = Map.of("content", poetryRequestDto.getTopic(),
                    "style", poetryRequestDto.getStyle(),
                    "language", poetryRequestDto.getLanguage(),
                    "lines", poetryRequestDto.getLines());
            String prompt = template.create(paramMap).getContents();
            return chatClient.prompt().user(prompt).call().entity(PoetryResponseDto.class);

        } catch (Exception e) {
            return new PoetryResponseDto(
                    poetryRequestDto.getTopic(),
                    poetryRequestDto.getStyle(),
                    poetryRequestDto.getLanguage(),
                    poetryRequestDto.getLines(),
                    List.of("AI service temporarily unavailable", "", "", "")
            );
        }
    }
}

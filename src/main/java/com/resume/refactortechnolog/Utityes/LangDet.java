package com.resume.refactortechnolog.Utityes;

import com.github.pemistahl.lingua.api.Language;
import com.github.pemistahl.lingua.api.LanguageDetector;
import lombok.extern.log4j.Log4j2;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.stream.Collectors;

@Component
@Log4j2
public class LangDet {


 private final LanguageDetector detector;

    public LangDet(LanguageDetector detector) {
        this.detector = detector;
    }


    public String detect(String text) {
        Map<Language, Double> probabilities = detector.computeLanguageConfidenceValues(text);
        String languages = probabilities.entrySet().stream()
                .filter(entry -> entry.getValue() > 0.9)
                .map(entry -> entry.getKey().toString())
                .collect(Collectors.joining("_"));


        if (languages.isEmpty()) {
            languages = detector.detectLanguageOf(text).toString();
        }


        return languages;

    }





}

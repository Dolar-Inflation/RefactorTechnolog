package com.resume.refactortechnolog.Utityes;

import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Component;

@Component
@Log4j2
public class LanguageDetector {

    private final LanguageDetector detector;


    public LanguageDetector(LanguageDetector detector) {
        this.detector = detector;
    }

    public String detectLanguage(String text) {
        log.info(detector.detectLanguage(text));
        return detector.detectLanguage(text);
    }

}

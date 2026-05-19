package com.resume.refactortechnolog.Configuration;

import com.github.pemistahl.lingua.api.LanguageDetector;
import com.github.pemistahl.lingua.api.LanguageDetectorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LinguaConfig {

    @Bean
    public com.github.pemistahl.lingua.api.LanguageDetector linguaDetector() {
        return LanguageDetectorBuilder.fromAllLanguages().build();
    }

}

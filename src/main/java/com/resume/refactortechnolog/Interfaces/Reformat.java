package com.resume.refactortechnolog.Interfaces;

import org.springframework.stereotype.Component;

import java.io.File;
@Component
public interface Reformat {
    void reformat(File file);
}

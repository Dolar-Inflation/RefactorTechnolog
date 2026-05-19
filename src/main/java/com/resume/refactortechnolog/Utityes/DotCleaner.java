package com.resume.refactortechnolog.Utityes;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
@Component
public class DotCleaner {

    public void cleanFirstFiveParagraphs(File file) throws IOException {
        try (FileInputStream fis = new FileInputStream(file);
             XWPFDocument doc = new XWPFDocument(fis)) {

            List<XWPFParagraph> paragraphs = doc.getParagraphs();

            for (int i = 0; i < paragraphs.size() && i < 5; i++) {
                XWPFParagraph p = paragraphs.get(i);

                p.getRuns().forEach(run -> {
                    String text = run.getText(0);
                    if (text != null && text.contains(".")) {
                        run.setText(text.replace(".", ""), 0);
                    }
                });
            }

            try (FileOutputStream fos = new FileOutputStream(file)) {
                doc.write(fos);
            }
        }
    }

    private void replaceParagraphText(XWPFParagraph paragraph, String newText) {

        int runs = paragraph.getRuns().size();
        for (int i = runs - 1; i >= 0; i--) {
            paragraph.removeRun(i);
        }

        paragraph.createRun().setText(newText);
    }
}

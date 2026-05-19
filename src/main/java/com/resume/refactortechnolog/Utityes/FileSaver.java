package com.resume.refactortechnolog.Utityes;

import com.cybozu.labs.langdetect.LangDetectException;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Component
public class FileSaver {

    private final LangDet langDet;

    public FileSaver(LangDet langDet) {
        this.langDet = langDet;
    }


    public File saveFile(MultipartFile file) throws IOException, LangDetectException {
        StringBuilder sb = new StringBuilder();
        String uploadPath = System.getProperty("user.dir") + "/uploads";
        XWPFDocument doc = new XWPFDocument(file.getInputStream());
        for (XWPFParagraph p : doc.getParagraphs()) {
            sb.append(p.getText()).append("\n");
        }
        String text = sb.toString();



        String lang = langDet.detect(text);
        String originalName = file.getOriginalFilename();
        assert originalName != null;

        String extension = ".docx";

        String newName = originalName + "_" + lang + extension;

        File dir = new File(uploadPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File savedFile = new File(dir, newName);
        file.transferTo(savedFile);


        return savedFile;
    }

}

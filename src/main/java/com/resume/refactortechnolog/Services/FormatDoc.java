package com.resume.refactortechnolog.Services;

import com.resume.refactortechnolog.Interfaces.ReformatDoc;
import com.resume.refactortechnolog.Utityes.DotCleaner;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
@Service
public class FormatDoc implements ReformatDoc {


private final DotCleaner dotcleaner;

    public FormatDoc(DotCleaner dotcleaner) {
        this.dotcleaner = dotcleaner;
    }


    @Override
    public void reformat(File file) {
        try {

            dotcleaner.cleanFirstFiveParagraphs(file);

        }
        catch (IOException e) {
            e.printStackTrace();
        }

    }


}

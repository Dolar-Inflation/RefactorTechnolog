package com.resume.refactortechnolog.Services;

import com.resume.refactortechnolog.Interfaces.ReformatBiz;
import com.resume.refactortechnolog.Utityes.BizFormatter;
import com.resume.refactortechnolog.Utityes.DotCleaner;
import org.springframework.stereotype.Service;

import java.io.File;


@Service
public class FormatBiz implements ReformatBiz {



    private final DotCleaner dotCleaner;
    private final BizFormatter bizFormatter;

    public FormatBiz(DotCleaner dotCleaner, BizFormatter bizFormatter) {

        this.dotCleaner = dotCleaner;
        this.bizFormatter = bizFormatter;
    }

    @Override
    public void reformat(File file) {
        try {
            bizFormatter.replaceSymbolsInDocument(file);
            dotCleaner.cleanFirstFiveParagraphs(file);

        }
        catch (Exception e) {
            e.printStackTrace();
        }



    }
}

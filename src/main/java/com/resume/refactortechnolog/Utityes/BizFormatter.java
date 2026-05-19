package com.resume.refactortechnolog.Utityes;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
@Component
public class BizFormatter {

//    public void replaceSymbolsInDocument(File file) throws IOException {
//        try (FileInputStream fis = new FileInputStream(file);
//             XWPFDocument doc = new XWPFDocument(fis)) {
//
//            for (XWPFParagraph paragraph : doc.getParagraphs()) {
//                for (XWPFRun run : paragraph.getRuns()) {
//                    String text = run.getText(0);
//                    if (text != null) {
//                        String replaced = replaceSymbols(text);
//                        if (!replaced.equals(text)) {
//                            run.setText(replaced, 0);
//                        }
//                    }
//                }
//            }
//
//            try (FileOutputStream fos = new FileOutputStream(file)) {
//                doc.write(fos);
//            }
//        }
//    }
public void replaceSymbolsInDocument(File file) throws IOException {
    try (FileInputStream fis = new FileInputStream(file);
         XWPFDocument doc = new XWPFDocument(fis)) {


        doc.getParagraphs().forEach(this::processParagraph);


        doc.getTables().forEach(table ->
                table.getRows().forEach(row ->
                        row.getTableCells().forEach(cell ->
                                cell.getParagraphs().forEach(this::processParagraph)
                        )
                )
        );


        doc.getHeaderList().forEach(header ->
                header.getParagraphs().forEach(this::processParagraph)
        );


        doc.getFooterList().forEach(footer ->
                footer.getParagraphs().forEach(this::processParagraph)
        );

        try (FileOutputStream fos = new FileOutputStream(file)) {
            doc.write(fos);
        }
    }
}

    private void processParagraph(XWPFParagraph paragraph) {
        for (XWPFRun run : paragraph.getRuns()) {
            String text = run.getText(0);
            if (text != null) {
                String replaced = replaceSymbols(text);
                if (!replaced.equals(text)) {
                    run.setText(replaced, 0);
                }
            }
        }
    }
    private String replaceSymbols(String text) {
        return text
                .replace("–", "-")
                .replace("—", "-")
                .replace("«", "\"")
                .replace("»", "\"")
                .replace("±", "(+/-)");
    }



}

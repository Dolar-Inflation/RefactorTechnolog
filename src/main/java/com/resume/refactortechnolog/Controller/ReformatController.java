package com.resume.refactortechnolog.Controller;

import com.cybozu.labs.langdetect.LangDetectException;
import com.resume.refactortechnolog.Interfaces.Reformat;
import com.resume.refactortechnolog.Interfaces.ReformatBiz;
import com.resume.refactortechnolog.Utityes.FileSaver;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

@RestController
public class ReformatController {


    private final Map<String, Reformat> reformatters;
    private final FileSaver fileSaver;

    public ReformatController(Map<String, Reformat> reformatters, FileSaver fileSaver) {
        this.reformatters = reformatters;
        this.fileSaver = fileSaver;
    }


    @PostMapping("/upload")
    public  ResponseEntity<Resource> send(@RequestParam("file") MultipartFile multipartFile,
                                         @RequestParam("type") String type) throws IOException, LangDetectException {
        File file = fileSaver.saveFile(multipartFile);
        Reformat formatter = reformatters.get(type);
        formatter.reformat(file);

        Path path = file.toPath();
        ByteArrayResource resource = new ByteArrayResource(Files.readAllBytes(path));

        String encodedFilename = URLEncoder.encode(file.getName(), StandardCharsets.UTF_8)
                .replaceAll("\\+", "%20");

        String contentDisposition = "attachment; filename=\"" + encodedFilename + "\"; filename*=UTF-8''" + encodedFilename;

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, contentDisposition)
                .contentLength(file.length())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }





//        Reformat formatter = reformatters.get(type);
//        formatter.reformat(file);
//        return file;
    }




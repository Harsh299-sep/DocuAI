package com.example.rag;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FileUploader {

    private static final Logger log = LoggerFactory.getLogger(FileUploader.class);

    @Autowired
    FileChunker chnker;

    @PostMapping("/upload")
    public String upload(@RequestParam String filePath) {
        log.info("Received upload request for file: {}", filePath);
        chnker.chunkFile(filePath, 100);
        log.info("File chunked successfully: {}", filePath);
        return "File uploaded and chunked successfully!";
    }

}

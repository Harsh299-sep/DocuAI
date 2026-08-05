package com.example.rag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.io.File;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

@Component
public class FileChunker {  
    private static final Logger logger = LoggerFactory.getLogger(FileChunker.class);

    public ArrayList<String> chunkFile(String filePath, int chunkSize) 
    {
        logger.info("Chunking file: {} into chunks of size: {}", filePath, chunkSize);

        ArrayList<String> chunks = new ArrayList<>();

        File file = new File(filePath);
        if(!file.exists())
        {
            logger.error("File not found: {}", filePath);
            return chunks;
        }

        try(BufferedReader reader = new BufferedReader(new FileReader(file))) 
        {
            String line;
            while((line = reader.readLine()) != null)
            {
                chunks.add(line);
            }
        }
        catch(IOException e)
        {
            logger.error("Failed to read file: {}", filePath, e);
        }

        for(int i = 0; i < chunks.size(); i++)
        {
            logger.info("Chunk {}: {}", i, chunks.get(i));
        }

        return chunks;
    }
}

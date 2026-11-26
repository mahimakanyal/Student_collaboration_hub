
package com.sch.studentcollaborationhub.service;

import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;

@Service
public class DocumentTextService {

    private final Tika tika = new Tika();

    public String extractText(String filePath)
            throws IOException, TikaException {

        File file = new File(filePath);

        if (!file.exists() || !file.isFile()) {
            throw new IOException("Uploaded document not found.");
        }

        String text = tika.parseToString(file);

        if (text == null || text.trim().isEmpty()) {
            throw new IOException(
                    "No readable text found in this document."
            );
        }

        return text.trim();
    }
}

package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Collection;
import java.util.Objects;


public class Writer {
    private static final Logger log = LoggerFactory.getLogger(Writer.class);

    public static <T> void writeFile(Path filePath, Collection<T> content, boolean append) {
        Objects.requireNonNull(filePath);
        if (content == null || content.isEmpty()) {
            log.info("No content to write to {}", filePath);
            return;
        }
        try {
            if (filePath.getParent() != null) {
                Files.createDirectories(filePath.getParent());
            }

            OpenOption[] options = append
                    ? new OpenOption[]{StandardOpenOption.CREATE, StandardOpenOption.APPEND}
                    : new OpenOption[]{StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING};


            try (BufferedWriter writer = Files.newBufferedWriter(filePath, StandardCharsets.UTF_8, options)) {
                for (T item : content) {
                    writer.write(item.toString());
                    writer.newLine();
                }
                writer.flush();
            }
            log.info("Wrote {} lines to {}", content.size(), filePath);
        } catch (IOException e) {
            log.error("Error writing to file {}", filePath, e);
        }
    }
}

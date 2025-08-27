package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;


public class FileHandler {
    private static final Logger log = LoggerFactory.getLogger(FileHandler.class);
    private final List<Path> paths;

    public FileHandler(List<String> filesPaths) {
        Objects.requireNonNull(filesPaths, "filesPaths == null");
        if (filesPaths.isEmpty()) {
            throw new IllegalArgumentException("No files provided");
        }
        this.paths = filesPaths.stream().map(Paths::get).toList();
    }


    public void forEachLine(Consumer<String> action) throws IOException {
        for (Path path : paths) {
            if (!Files.exists(path)) {
                log.warn("File not found: {}", path);
                continue;
            }
            try (BufferedReader reader = Files.newBufferedReader(path)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    action.accept(line);
                }
            } catch (IOException e) {
                log.error("Error reading file {}", path, e);
                throw e;
            }
        }
    }
}
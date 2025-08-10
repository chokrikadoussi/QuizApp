package com.univ.quizapp.repo.storage;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Minimal JSON storage utility (not optimized for concurrency). */
public class JsonStore {
    private final ObjectMapper mapper = new ObjectMapper();
    private final Path filePath;

    public JsonStore(Path filePath) {
        this.filePath = filePath;
        try {
            Files.createDirectories(filePath.getParent());
            if (!Files.exists(filePath)) {
                Files.writeString(filePath, "[]");
            }
        } catch (IOException e) {
            throw new RuntimeException("Cannot init JsonStore: " + filePath, e);
        }
    }

    public synchronized <T> List<T> readList(TypeReference<List<T>> typeRef) {
        try {
            return mapper.readValue(filePath.toFile(), typeRef);
        } catch (IOException e) {
            throw new RuntimeException("Read error: " + filePath, e);
        }
    }

    public synchronized void writeList(List<?> list) {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(filePath.toFile(), list);
        } catch (IOException e) {
            throw new RuntimeException("Write error: " + filePath, e);
        }
    }
}

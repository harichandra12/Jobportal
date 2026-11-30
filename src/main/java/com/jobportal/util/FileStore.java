package com.jobportal.util;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;
import javax.servlet.http.Part;

// Stores uploaded resumes OUTSIDE the web folder, so they cannot be opened by URL.
// Default folder: <your user home>/jobportal-uploads
public class FileStore {

    public static final Path DIR = Paths.get(System.getProperty("user.home"), "jobportal-uploads");
    public static final long MAX_BYTES = 2L * 1024 * 1024;   // 2 MB

    // Returns the full path for a stored file name, or null if the name is not one we generated.
    public static Path resolve(String name) {
        if (name == null || !name.matches("[a-f0-9\\-]{36}\\.pdf")) return null;
        return DIR.resolve(name);
    }

    // Validates (PDF only, max 2 MB) and saves with a random name. Returns the new file name.
    public static String savePdf(Part part) throws IOException {
        if (part.getSize() > MAX_BYTES) {
            throw new IllegalArgumentException("File too large (max 2 MB).");
        }
        String original = part.getSubmittedFileName();
        if (original == null || !original.toLowerCase().endsWith(".pdf")) {
            throw new IllegalArgumentException("Only PDF files are allowed.");
        }
        byte[] data;
        try (InputStream in = part.getInputStream()) {
            data = in.readAllBytes();
        }
        // A real PDF starts with the bytes "%PDF-"
        if (data.length < 5 || data.length > MAX_BYTES
                || data[0] != '%' || data[1] != 'P' || data[2] != 'D' || data[3] != 'F' || data[4] != '-') {
            throw new IllegalArgumentException("That file is not a valid PDF.");
        }
        Files.createDirectories(DIR);
        String name = UUID.randomUUID().toString() + ".pdf";
        Files.write(DIR.resolve(name), data);
        return name;
    }

    public static void delete(String name) {
        Path p = resolve(name);
        if (p == null) return;
        try { Files.deleteIfExists(p); } catch (IOException ignored) { }
    }
}

package com.example.settings;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {

    public static void main(String[] args) throws IOException {
        Path file = Path.of(args.length > 0 ? args[0] : "settings.yml");
        try (InputStream in = Files.newInputStream(file)) {
            AppSettings settings = new SettingsLoader().load(in);
            System.out.println(new SettingsWriter().write(settings));
        }
    }
}

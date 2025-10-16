/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.utils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.logging.LogManager;
import java.util.logging.Logger;

public class AppLogger {

    static {
        try {
            Path logDir = Paths.get("logs");
            if (!Files.exists(logDir)) {
                Files.createDirectories(logDir);
                System.out.println("Directorio logs creado en: " + logDir.toAbsolutePath());
            } else {
                System.out.println("Directorio logs existe en: " + logDir.toAbsolutePath());
            }

            try (InputStream stream = AppLogger.class.getClassLoader().getResourceAsStream("logging.properties")) {
                if (stream == null) {
                    System.err.println("No se encontró logging.properties en el classpath");
                } else {
                    LogManager.getLogManager().readConfiguration(stream);
                    System.out.println("Archivo logging.properties cargado desde resources");
                }
            }

            System.out.println("Directorio de trabajo actual: " + System.getProperty("user.dir"));
        } catch (IOException e) {
            System.err.println("Error cargando configuración de logging: " + e.getMessage());
        }
    }

    public static Logger getLogger(Class<?> clazz) {
        return Logger.getLogger(clazz.getName());
    }
}

package com.duoc.consumidorauditoria.service;

import com.duoc.consumidorauditoria.config.RabbitMQConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class AuditoriaService {

    private final ObjectMapper objectMapper = new ObjectMapper();
    
    // Carpeta donde se guardarán los archivos
    private static final String CARPETA_AUDITORIA = "auditoria_logs";

    @RabbitListener(queues = RabbitMQConfig.QUEUE_HORARIOS)
    public void recibirMensaje(String mensajeJson) {
        try {
            System.out.println("Mensaje de horario recibido: " + mensajeJson);

            //Crear la carpeta si no existe
            Path rutaCarpeta = Paths.get(CARPETA_AUDITORIA);
            if (!Files.exists(rutaCarpeta)) {
                Files.createDirectories(rutaCarpeta);
                System.out.println("Carpeta creada: " + rutaCarpeta.toAbsolutePath());
            }

            //Generar un nombre único para el archivo
            String nombreArchivo = "ruta_update_" + UUID.randomUUID().toString() + ".json";
            File archivoFinal = new File(rutaCarpeta.toFile(), nombreArchivo);

            //Escribir el JSON recibido dentro del archivo
            objectMapper.writeValue(archivoFinal, objectMapper.readTree(mensajeJson));

            System.out.println(">> Auditoría generada exitosamente: " + archivoFinal.getName());

        } catch (IOException e) {
            System.err.println("Error al escribir archivo de auditoría: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
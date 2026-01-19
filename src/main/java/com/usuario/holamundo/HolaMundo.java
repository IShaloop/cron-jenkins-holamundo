package com.usuario.holamundo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HolaMundo {
    public static void main(String[] args) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String ahora = LocalDateTime.now().format(fmt);
        System.out.println("Hola Mundo desde Jenkins! Fecha y hora: " + ahora);
        System.out.println("Despliegue local exitoso en directorio de trabajo.");
    }
}

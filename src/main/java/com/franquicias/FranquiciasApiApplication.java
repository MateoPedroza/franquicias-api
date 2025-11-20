package com.franquicias;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación Spring Boot para la gestión de Franquicias.
 * 
 * Esta clase inicia la aplicación Spring Boot y configura automáticamente
 * todos los componentes necesarios mediante la anotación @SpringBootApplication,
 * que incluye:
 * - @Configuration: Define esta clase como fuente de configuración
 * - @EnableAutoConfiguration: Habilita la configuración automática de Spring Boot
 * - @ComponentScan: Escanea el paquete y subpaquetes en busca de componentes
 * 
 * @author Mateo Pedroza Bedoya
 * @version 1.0
 */
@SpringBootApplication
public class FranquiciasApiApplication {

    /**
     * Método principal que inicia la aplicación Spring Boot.
     * 
     * @param args Argumentos de línea de comandos (no utilizados en esta aplicación)
     */
    public static void main(String[] args) {
        SpringApplication.run(FranquiciasApiApplication.class, args);
    }
}


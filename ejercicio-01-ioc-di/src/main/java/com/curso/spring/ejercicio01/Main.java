package com.curso.spring.ejercicio01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

// ============================================================
// @SpringBootApplication haciendo commit
// ============================================================
// Es un atajo que combina 3 anotaciones:
//   1. @Configuration      → esta clase puede definir beans
//   2. @EnableAutoConfiguration → Spring Boot configura cosas automáticamente
//   3. @ComponentScan      → Spring escanea este paquete buscando
//                            @Component, @Service, @Repository, etc.
//                            y los registra como beans.
// ============================================================
@SpringBootApplication
public class Main {

    public static void main(String[] args) {

        // ============================================================
        // ApplicationContext = El Contenedor IoC de Spring
        // ============================================================
        // SpringApplication.run() arranca el contenedor.
        // Spring escanea el paquete, encuentra MotorGasolina y Coche,
        // crea los beans en el orden correcto e inyecta las dependencias.
        // Tú no llamaste "new" en ningún momento. Eso es la IoC.
        // ============================================================
        ApplicationContext contenedor = SpringApplication.run(Main.class, args);

        // Le pedimos al contenedor el bean de tipo Coche.
        // Spring ya lo tiene listo con su Motor inyectado.
        Coche miCoche = contenedor.getBean(Coche.class);

        miCoche.arrancar();

        // ============================================================
        // SALIDA ESPERADA EN CONSOLA:
        //   El coche está arrancando...
        //   Motor de GASOLINA encendido: Vroom Vroom!
        //   ¡El coche está en marcha!
        // ============================================================
    }
}

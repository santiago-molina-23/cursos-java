package com.curso.spring.ejercicio01;

// ============================================================
// INTERFAZ: Motor
// ============================================================
// Una interfaz define un CONTRATO: "cualquier cosa que sea un
// Motor debe saber encenderse".
//
// Usar una interfaz aquí es clave para la Inyección de
// Dependencias: el Coche depende de la ABSTRACCIÓN (Motor),
// no de una implementación concreta (MotorGasolina).
// Esto se llama el principio "Depende de abstracciones".
// ============================================================
public interface Motor {

    void encender();
}

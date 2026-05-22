package com.curso.spring.ejercicio01;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// ============================================================
// ESCENARIO 1 — SIN Inyección de Dependencias (para comparar)
// ============================================================
// Si NO usáramos Spring, el Coche fabricaría su propio motor:
//
//   class CocheSinDI {
//       private Motor motor;
//
//       public CocheSinDI() {
//           // ❌ PROBLEMA: el Coche está "acoplado" a MotorGasolina.
//           // Si mañana quieres un MotorElectrico, tienes que
//           // modificar el código interno del Coche.
//           // Además, en los tests no puedes simular (mockear) el motor.
//           this.motor = new MotorGasolina();
//       }
//   }
//
// ============================================================


// ============================================================
// ESCENARIO 2 — CON Inyección de Dependencias (la forma Spring)
// ============================================================

// @Service es igual a @Component pero semánticamente indica
// que esta clase contiene LÓGICA DE NEGOCIO.
// Otras variantes: @Repository (acceso a datos), @Controller (web).
// Todas le dicen a Spring: "gestiona este bean".
@Service
public class Coche {

    // El Coche DEPENDE de un Motor, pero no sabe cuál ni cómo crearlo.
    // Solo conoce la interfaz (el contrato).
    private final Motor motor;

    // ============================================================
    // @Autowired — Inyección por Constructor (la forma recomendada)
    // ============================================================
    // Spring ve este constructor y piensa:
    // "Coche necesita un Motor. Yo tengo registrado un MotorGasolina
    // que implementa Motor. Lo creo y se lo paso aquí."
    //
    // Ventajas vs inyección por campo (@Autowired directo en el atributo):
    //   ✅ El objeto siempre está completo al crearse (no puede ser null).
    //   ✅ Facilita los tests unitarios (puedes pasar un mock manualmente).
    //   ✅ Permite declarar el campo como "final" (inmutable).
    // ============================================================
    @Autowired
    public Coche(Motor motor) {
        // Spring inyecta el motor aquí. El Coche no usó "new" en ningún momento.
        this.motor = motor;
    }

    public void arrancar() {
        System.out.println("El coche está arrancando...");
        // Llama al motor que Spring le entregó. No sabe si es gasolina o eléctrico.
        motor.encender();
        System.out.println("¡El coche está en marcha!");
    }
}

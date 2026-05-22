package com.curso.spring.ejercicio01;

import org.springframework.stereotype.Component;

// ============================================================
// @Component
// ============================================================
// Esta anotación le dice al Contenedor de Spring:
// "Oye Spring, registra esta clase. Tú serás el responsable
// de crear y gestionar los objetos (beans) de esta clase."
//
// Un "Bean" es simplemente un objeto que Spring crea,
// configura y administra por ti. Ya no usas "new MotorGasolina()".
// ============================================================
@Component
public class MotorGasolina implements Motor {

    @Override
    public void encender() {
        System.out.println("Motor de GASOLINA encendido: Vroom Vroom!");
    }
}

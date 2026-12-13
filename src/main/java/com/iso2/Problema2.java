package com.iso2;

public class Problema2 {

    public static void main(String[] args) {

        Estudiante estudiante = new Estudiante(
            8.0f,   // Nota media
            10000,  // Renta familiar
            60,     // Distancia al campus (km)
            0.10f,  // Discapacidad (10 %)
            2       // Número de hermanos
        );

        CalculadoraBecas calculadora = new CalculadoraBecas();

        String resultado = calculadora.determinarTipoBeca(estudiante);

        System.out.println(resultado);
    }

    // Conservamos el metodo original por compatibilidad
    public static String determinarTipoBeca(
            float notaMedia,
            int rentaFamiliar,
            int distanciaCampus,
            float gradoDiscapacidad,
            int numeroHermanos) {

        Estudiante estudiante = new Estudiante(
            notaMedia,
            rentaFamiliar,
            distanciaCampus,
            gradoDiscapacidad,
            numeroHermanos
        );

        return new CalculadoraBecas().determinarTipoBeca(estudiante);
    }
}

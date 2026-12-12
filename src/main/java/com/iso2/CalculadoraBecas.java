package com.iso2;

public class CalculadoraBecas {

    public String determinarTipoBeca(Estudiante estudiante) {

        if (estudiante == null) {
            throw new IllegalArgumentException(
                "El estudiante no puede ser nulo."
            );
        }

        float nota = estudiante.getNotaMedia();
        int renta = estudiante.getRentaFamiliar();
        int distancia = estudiante.getDistanciaCampus();
        float discapacidad = estudiante.getGradoDiscapacidad();
        int hermanos = estudiante.getNumeroHermanos();

        // Prioridad 1: Beca de Excelencia
        if (nota >= 8.5f && renta < 30000) {
            return "Beca de Excelencia";
        }

        // Prioridad 2: Beca de Inclusión
        if (discapacidad >= 0.33f && nota >= 5.0f) {
            return "Beca de Inclusión";
        }

        // Prioridad 3: Beca de Residencia
        if (nota >= 6.5f && nota < 8.5f
                && renta < 20000 && distancia > 50) {
            return "Beca de Residencia";
        }

        // Prioridad 4: Beca de Familia Numerosa
        if (nota >= 5.0f && renta < 15000
                && hermanos >= 3) {
            return "Beca de Familia Numerosa";
        }

        return "Ninguna";
    }
}
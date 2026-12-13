package com.iso2;

public class Estudiante {

    private final float notaMedia;
    private final int rentaFamiliar;
    private final int distanciaCampus;
    private final float gradoDiscapacidad;
    private final int numeroHermanos;

    public Estudiante(float notaMedia, int rentaFamiliar,
                      int distanciaCampus, float gradoDiscapacidad,
                      int numeroHermanos) {

        if (!Float.isFinite(notaMedia) || notaMedia < 0 || notaMedia > 10) {
            throw new IllegalArgumentException("La nota debe estar entre 0 y 10");
        }

        if (rentaFamiliar < 0 || distanciaCampus < 0 || numeroHermanos < 0) {
            throw new IllegalArgumentException("Los valores no pueden ser negativos");
        }

        if (!Float.isFinite(gradoDiscapacidad)
                || gradoDiscapacidad < 0 || gradoDiscapacidad > 1) {
            throw new IllegalArgumentException("Discapacidad no válida");
        }

        this.notaMedia = notaMedia;
        this.rentaFamiliar = rentaFamiliar;
        this.distanciaCampus = distanciaCampus;
        this.gradoDiscapacidad = gradoDiscapacidad;
        this.numeroHermanos = numeroHermanos;
    }

    public float getNotaMedia() {
        return notaMedia;
    }

    public int getRentaFamiliar() {
        return rentaFamiliar;
    }

    public int getDistanciaCampus() {
        return distanciaCampus;
    }

    public float getGradoDiscapacidad() {
        return gradoDiscapacidad;
    }

    public int getNumeroHermanos() {
        return numeroHermanos;
    }
}
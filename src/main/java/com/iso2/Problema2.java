

public class Problema2 {

    public static void main(String[] args) {
        System.out.println(
            determinarTipoBeca(8f, 10000, 30, 0.1f, 5)
        );
    }

    /**
     * Determina el tipo de beca de un estudiante.
     *
     * Suposiciones:
     * - La nota media esta comprendida entre 0 y 10.
     * - El grado de discapacidad se expresa entre 0 y 1.
     * - La renta, distancia y numero de hermanos
     *   no pueden ser negativos.
     * - Si coinciden varias becas, se sigue este orden:
     *   Excelencia, Inclusion, Residencia y Familia Numerosa.
     * - Si no cumple ningun requisito, devuelve "Ninguna".
     */
    public static String determinarTipoBeca(
            float notaMedia,
            int rentaFamiliar,
            int distDomicilio,
            float gradoDiscapacidad,
            int numHermanos) {

        // Validacion de los datos de entrada
        if (!Float.isFinite(notaMedia)
                || notaMedia < 0 || notaMedia > 10) {
            throw new IllegalArgumentException(
                "La nota media debe estar entre 0 y 10."
            );
        }

        if (rentaFamiliar < 0) {
            throw new IllegalArgumentException(
                "La renta familiar no puede ser negativa."
            );
        }

        if (distDomicilio < 0) {
            throw new IllegalArgumentException(
                "La distancia no puede ser negativa."
            );
        }

        if (!Float.isFinite(gradoDiscapacidad)
                || gradoDiscapacidad < 0
                || gradoDiscapacidad > 1) {
            throw new IllegalArgumentException(
                "La discapacidad debe estar entre 0 y 1."
            );
        }

        if (numHermanos < 0) {
            throw new IllegalArgumentException(
                "El numero de hermanos no puede ser negativo."
            );
        }

        String beca = "Ninguna";

        if (notaMedia >= 8.5f
                && rentaFamiliar < 30000) {

            beca = "Beca de Excelencia";

        } else if (gradoDiscapacidad >= 0.33f
                && notaMedia >= 5f) {

            beca = "Beca de Inclusión";

        } else if (notaMedia >= 6.5f
                && notaMedia <= 8.4f
                && rentaFamiliar < 20000
                && distDomicilio > 50) {

            beca = "Beca de Residencia";

        } else if (notaMedia >= 5f
                && rentaFamiliar < 15000
                && numHermanos >= 3) {

            beca = "Beca de Familia Numerosa";
        }

        return beca;
    }
}

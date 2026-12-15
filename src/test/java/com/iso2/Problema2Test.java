package com.iso2;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Problema2Test {

    private static final String NONE = "Ninguna";
    private static final String EXCELLENCE = "Beca de Excelencia";
    private static final String INCLUSION = "Beca de Inclusión";
    private static final String RESIDENCY = "Beca de Residencia";
    private static final String LARGE_FAMILY = "Beca de Familia Numerosa";

    private static final float[] NOTES = {
        0.0f, 3.0f, 4.99f, 5.0f, 5.75f, 6.49f, 6.5f,
        7.5f, 8.45f, 8.49f, 8.5f, 9.25f, 10.0f
    };
    private static final int[] INCOMES = {
        0, 5000, 14999, 15000, 17500, 19999, 20000,
        25000, 29999, 30000, 50000, Integer.MAX_VALUE
    };
    private static final int[] DISTANCES = {0, 20, 50, 51, 100};
    private static final float[] DISABILITIES = {0.0f, 0.15f, 0.32f, 0.33f, 0.6f, 1.0f};
    private static final int[] SIBLINGS = {0, 1, 2, 3, 5};

    private static final String[] PAIRWISE_BY_NOTE = {
        "0,0,0,0,N;1,1,1,1,N;2,2,2,2,N;3,3,3,3,N;4,4,4,4,N;5,0,5,1,N;6,0,1,2,N;7,0,2,3,N;8,0,3,4,N;9,0,4,0,N;10,0,5,1,N;11,0,0,2,N",
        "0,1,2,4,N;1,0,0,3,N;2,3,1,0,N;3,2,4,1,N;4,0,3,2,N;5,4,0,0,N;6,1,5,0,N;7,1,0,2,N;8,1,4,3,N;9,1,3,1,N;10,1,1,3,N;11,1,1,4,N",
        "0,2,1,3,N;1,3,2,0,N;2,0,0,4,N;3,1,5,2,N;4,1,0,1,N;5,1,3,0,N;6,4,2,1,N;7,2,3,0,N;8,2,0,0,N;9,2,5,4,N;10,2,4,2,N;11,2,2,0,N",
        "0,3,4,1,I;1,2,3,2,I;2,1,5,3,I;3,0,0,0,N;4,2,1,0,N;5,2,2,4,N;6,2,0,3,N;7,4,1,1,N;8,3,5,2,I;9,3,0,2,N;10,3,2,4,N;11,3,3,1,I",
        "0,4,3,2,I;1,0,4,4,I;2,1,0,1,N;3,2,1,0,N;4,3,2,3,N;5,3,1,2,N;6,3,3,4,I;7,3,5,4,I;8,4,1,1,N;9,4,1,3,N;10,4,5,0,I;11,4,4,3,I",
        "0,1,5,0,I;1,4,0,1,N;2,1,3,2,I;3,2,2,4,N;4,3,1,3,N;5,0,4,3,I;6,0,4,0,I;7,0,4,0,I;8,0,2,0,N;9,0,2,0,N;10,0,3,0,I;11,0,5,0,I",
        "0,0,0,0,N;1,1,5,1,I;2,4,4,2,I;3,2,1,3,N;4,3,2,4,R;5,0,3,0,I;6,0,0,0,N;7,0,0,0,N;8,0,0,0,N;9,0,0,0,N;10,0,0,0,N;11,0,0,0,N",
        "0,0,0,0,N;1,1,1,1,N;2,2,2,2,N;3,4,3,3,I;4,3,5,4,I;5,0,4,0,I;6,0,0,0,N;7,0,0,0,N;8,0,0,0,N;9,0,0,0,N;10,0,0,0,N;11,0,0,0,N",
        "0,0,0,0,N;1,1,1,1,N;2,2,2,2,N;3,3,3,3,I;4,4,4,4,I;5,0,5,0,I;6,0,0,0,N;7,0,0,0,N;8,0,0,0,N;9,0,0,0,N;10,0,0,0,N;11,0,0,0,N",
        "0,0,0,0,N;1,1,1,1,N;2,2,2,2,N;3,3,3,3,I;4,4,4,4,I;5,0,5,0,I;6,0,0,0,N;7,0,0,0,N;8,0,0,0,N;9,0,0,0,N;10,0,0,0,N;11,0,0,0,N",
        "0,0,0,0,E;1,1,1,1,E;2,2,2,2,E;3,3,3,3,E;4,4,4,4,E;5,0,5,0,E;6,0,0,0,E;7,0,0,0,E;8,0,0,0,E;9,0,0,0,N;10,0,0,0,N;11,0,0,0,N",
        "0,0,0,0,E;1,1,1,1,E;2,2,2,2,E;3,3,3,3,E;4,4,4,4,E;5,0,5,0,E;6,0,0,0,E;7,0,0,0,E;8,0,0,0,E;9,0,0,0,N;10,0,0,0,N;11,0,0,0,N",
        "0,0,0,0,E;1,1,1,1,E;2,2,2,2,E;3,3,3,3,E;4,4,4,4,E;5,0,5,0,E;6,0,0,0,E;7,0,0,0,E;8,0,0,0,E;9,0,0,0,N;10,0,0,0,N;11,0,0,0,N"
    };

    @Test
    @DisplayName("NV-01..NV-18: valores no válidos (CE, VL y CJ)")
    void testInvalidEquivalenceBoundaryAndErrorGuessCases() {
        TestInput[] invalidCases = {
            input(-5.0f, 25000, 20, 0.15f, 1),
            input(-0.01f, 25000, 20, 0.15f, 1),
            input(10.01f, 25000, 20, 0.15f, 1),
            input(15.0f, 25000, 20, 0.15f, 1),
            input(Float.NaN, 25000, 20, 0.15f, 1),
            input(Float.POSITIVE_INFINITY, 25000, 20, 0.15f, 1),
            input(7.5f, -1000, 20, 0.15f, 1),
            input(7.5f, -1, 20, 0.15f, 1),
            input(7.5f, 25000, -10, 0.15f, 1),
            input(7.5f, 25000, -1, 0.15f, 1),
            input(7.5f, 25000, 20, -0.5f, 1),
            input(7.5f, 25000, 20, -0.01f, 1),
            input(7.5f, 25000, 20, 1.01f, 1),
            input(7.5f, 25000, 20, 1.5f, 1),
            input(7.5f, 25000, 20, Float.NaN, 1),
            input(7.5f, 25000, 20, 33.0f, 1),
            input(7.5f, 25000, 20, 0.15f, -3),
            input(7.5f, 25000, 20, 0.15f, -1)
        };

        for (int i = 0; i < invalidCases.length; i++) {
            assertIllegalArgument("NV-" + (i + 1), invalidCases[i]);
        }
    }

    @Test
    @DisplayName("EU-01..EU-13: each use")
    void testEachUseCases() {
        TestInput[] cases = {
            input(0.0f, 0, 0, 0.0f, 0, NONE),
            input(3.0f, 5000, 20, 0.15f, 1, NONE),
            input(4.99f, 14999, 50, 0.32f, 2, NONE),
            input(5.0f, 15000, 51, 0.33f, 3, INCLUSION),
            input(5.75f, 17500, 100, 0.6f, 5, INCLUSION),
            input(6.49f, 19999, 0, 1.0f, 0, INCLUSION),
            input(6.5f, 20000, 20, 0.0f, 1, NONE),
            input(7.5f, 25000, 50, 0.15f, 2, NONE),
            input(8.45f, 29999, 51, 0.32f, 3, NONE),
            input(8.49f, 30000, 100, 0.33f, 5, INCLUSION),
            input(8.5f, 50000, 0, 0.6f, 0, INCLUSION),
            input(9.25f, Integer.MAX_VALUE, 20, 1.0f, 1, INCLUSION),
            input(10.0f, 0, 50, 0.0f, 2, EXCELLENCE)
        };

        for (int i = 0; i < cases.length; i++) {
            assertResult("EU-" + (i + 1), cases[i]);
        }
    }

    @Test
    @DisplayName("PW-1..PW-156: pairwise")
    void testPairwiseCases() {
        int caseNumber = 1;
        for (int noteIndex = 0; noteIndex < PAIRWISE_BY_NOTE.length; noteIndex++) {
            String[] rows = PAIRWISE_BY_NOTE[noteIndex].split(";");
            assertEquals(12, rows.length, "Each note value must have 12 pairwise cases");
            for (String row : rows) {
                String[] values = row.split(",");
                TestInput testCase = input(
                    NOTES[noteIndex],
                    INCOMES[Integer.parseInt(values[0])],
                    DISTANCES[Integer.parseInt(values[1])],
                    DISABILITIES[Integer.parseInt(values[2])],
                    SIBLINGS[Integer.parseInt(values[3])],
                    result(values[4])
                );
                assertResult("PW-" + caseNumber, testCase);
                caseNumber++;
            }
        }
        int executedCases = caseNumber - 1;
        assertEquals(156, executedCases, "PDF pairwise suite contains 156 cases");
    }

    @Test
    @DisplayName("DC-01..DC-10: cobertura de decisiones")
    void testDecisionCoverageCases() {
        TestInput[] cases = {
            input(Float.NaN, 25000, 20, 0.15f, 1),
            input(7.5f, -1, 20, 0.15f, 1),
            input(7.5f, 25000, -1, 0.15f, 1),
            input(7.5f, 25000, 20, 1.5f, 1),
            input(7.5f, 25000, 20, 0.15f, -1),
            input(9.25f, 25000, 20, 0.15f, 1, EXCELLENCE),
            input(7.5f, 25000, 20, 0.6f, 1, INCLUSION),
            input(7.5f, 17500, 100, 0.15f, 1, RESIDENCY),
            input(5.75f, 5000, 20, 0.15f, 5, LARGE_FAMILY),
            input(3.0f, 5000, 20, 0.15f, 1, NONE)
        };

        for (int i = 0; i < cases.length; i++) {
            if (cases[i].expected == null) {
                assertIllegalArgument("DC-" + (i + 1), cases[i]);
            } else {
                assertResult("DC-" + (i + 1), cases[i]);
            }
        }
    }

    @Test
    @DisplayName("MC-01..MC-24: cobertura MC/DC")
    void testModifiedConditionDecisionCases() {
        TestInput[] cases = {
            input(7.5f, 25000, 20, 0.15f, 1, NONE),
            input(Float.NaN, 25000, 20, 0.15f, 1),
            input(-0.01f, 25000, 20, 0.15f, 1),
            input(10.01f, 25000, 20, 0.15f, 1),
            input(7.5f, -1, 20, 0.15f, 1),
            input(7.5f, 25000, -1, 0.15f, 1),
            input(7.5f, 25000, 20, Float.NaN, 1),
            input(7.5f, 25000, 20, -0.01f, 1),
            input(7.5f, 25000, 20, 1.01f, 1),
            input(7.5f, 25000, 20, 0.15f, -1),
            input(9.25f, 25000, 20, 0.15f, 1, EXCELLENCE),
            input(8.49f, 25000, 20, 0.15f, 1, NONE),
            input(9.25f, 30000, 20, 0.15f, 1, NONE),
            input(7.5f, 25000, 20, 0.33f, 1, INCLUSION),
            input(7.5f, 25000, 20, 0.32f, 1, NONE),
            input(4.99f, 25000, 20, 0.33f, 1, NONE),
            input(7.5f, 19999, 51, 0.15f, 1, RESIDENCY),
            input(6.49f, 19999, 51, 0.15f, 1, NONE),
            input(7.5f, 20000, 51, 0.15f, 1, NONE),
            input(7.5f, 19999, 50, 0.15f, 1, NONE),
            input(5.0f, 14999, 20, 0.15f, 3, LARGE_FAMILY),
            input(4.99f, 14999, 20, 0.15f, 3, NONE),
            input(5.0f, 15000, 20, 0.15f, 3, NONE),
            input(5.0f, 14999, 20, 0.15f, 2, NONE)
        };

        for (int i = 0; i < cases.length; i++) {
            if (cases[i].expected == null) {
                assertIllegalArgument("MC-" + (i + 1), cases[i]);
            } else {
                assertResult("MC-" + (i + 1), cases[i]);
            }
        }
    }

    @Test
    @DisplayName("Estudiante nulo rechazado")
    void testNullStudentIsRejected() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new CalculadoraBecas().determinarTipoBeca(null),
            "A null student must be rejected"
        );
    }

    @Test
    @DisplayName("main imprime el resultado del ejemplo")
    void testMainPrintsExampleResult() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
        try {
            Problema2.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }
        assertEquals(RESIDENCY, output.toString().trim());
    }

    private void assertResult(String caseId, TestInput testCase) {
        assertEquals(
            testCase.expected,
            Problema2.determinarTipoBeca(
                testCase.note,
                testCase.income,
                testCase.distance,
                testCase.disability,
                testCase.siblings
            ),
            caseId
        );
    }

    private void assertIllegalArgument(String caseId, TestInput testCase) {
        assertThrows(
            IllegalArgumentException.class,
            () -> Problema2.determinarTipoBeca(
                testCase.note,
                testCase.income,
                testCase.distance,
                testCase.disability,
                testCase.siblings
            ),
            caseId + " must throw IllegalArgumentException"
        );
    }

    private static TestInput input(
            float note, int income, int distance, float disability, int siblings) {
        return new TestInput(note, income, distance, disability, siblings, null);
    }

    private static TestInput input(
            float note, int income, int distance, float disability, int siblings, String expected) {
        return new TestInput(note, income, distance, disability, siblings, expected);
    }

    private static String result(String abbreviation) {
        switch (abbreviation) {
            case "N":
                return NONE;
            case "E":
                return EXCELLENCE;
            case "I":
                return INCLUSION;
            case "R":
                return RESIDENCY;
            case "F":
                return LARGE_FAMILY;
            default:
                throw new IllegalArgumentException("Unknown expected result: " + abbreviation);
        }
    }

    private static final class TestInput {
        private final float note;
        private final int income;
        private final int distance;
        private final float disability;
        private final int siblings;
        private final String expected;

        private TestInput(
                float note, int income, int distance, float disability, int siblings, String expected) {
            this.note = note;
            this.income = income;
            this.distance = distance;
            this.disability = disability;
            this.siblings = siblings;
            this.expected = expected;
        }
    }
}

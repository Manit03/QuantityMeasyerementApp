public class QuantityMeasurementApp {
    // =========================================================
    // ======================= UC1 ===============================
    // Feet Equality Only
    // =========================================================
    static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Feet other = (Feet) obj;
            return Double.compare(this.value, other.value) == 0;
        }
    }

    // =========================================================
    // ======================= UC2 ===============================
    // Feet + Inches (Separate Classes)
    // =========================================================
    static class Inches {
        private final double value;

        public Inches(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Inches other = (Inches) obj;
            return Double.compare(this.value, other.value) == 0;
        }
    }

    public static boolean compareFeet(double v1, double v2) {
        return new Feet(v1).equals(new Feet(v2));
    }

    public static boolean compareInches(double v1, double v2) {
        return new Inches(v1).equals(new Inches(v2));
    }

    // =========================================================
    // ======================= UC3 ===============================
    // Generic Quantity (DRY Principle)
    // =========================================================

    enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0);

        private final double toFeetFactor;

        LengthUnit(double toFeetFactor) {
            this.toFeetFactor = toFeetFactor;
        }

        public double toFeet(double value) {
            return value * toFeetFactor;
        }
    }

    static class QuantityLength {
        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }
            this.value = value;
            this.unit = unit;
        }

        private double toFeet() {
            return unit.toFeet(value);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            QuantityLength other = (QuantityLength) obj;
            return Double.compare(this.toFeet(), other.toFeet()) == 0;
        }
    }

    // =========================================================
    // ======================= MAIN ==============================
    // =========================================================
    public static void main(String[] args) {

        System.out.println("=========== UC1 OUTPUT ===========");
        Feet f1 = new Feet(1.0);
        Feet f2 = new Feet(1.0);
        System.out.println("1.0 ft == 1.0 ft → " + f1.equals(f2));

        System.out.println("\n=========== UC2 OUTPUT ===========");
        System.out.println("1.0 ft == 1.0 ft → " + compareFeet(1.0, 1.0));
        System.out.println("1.0 inch == 1.0 inch → " + compareInches(1.0, 1.0));

        System.out.println("\n=========== UC3 OUTPUT ===========");
        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength q2 = new QuantityLength(12.0, LengthUnit.INCH);
        System.out.println("1 ft == 12 inch → " + q1.equals(q2));

        // Run Tests
        runTests();
    }

    // =========================================================
    // ======================= TESTS =============================
    // =========================================================
    public static void runTests() {
        System.out.println("\n=========== RUNNING TESTS ===========\n");

        // UC1 Tests
        testUC1_SameValue();
        testUC1_DifferentValue();

        // UC2 Tests
        testUC2_Feet();
        testUC2_Inches();

        // UC3 Tests
        testUC3_SameUnit();
        testUC3_CrossUnit();
        testUC3_DifferentValue();
        testUC3_NullComparison();
        testUC3_SameReference();

        System.out.println("\nAll tests executed!");
    }

    // ---------------- UC1 TESTS ----------------
    static void testUC1_SameValue() {
        assert new Feet(1.0).equals(new Feet(1.0));
        System.out.println("PASS: UC1 Same Value");
    }

    static void testUC1_DifferentValue() {
        assert !new Feet(1.0).equals(new Feet(2.0));
        System.out.println("PASS: UC1 Different Value");
    }

    // ---------------- UC2 TESTS ----------------
    static void testUC2_Feet() {
        assert compareFeet(1.0, 1.0);
        System.out.println("PASS: UC2 Feet");
    }

    static void testUC2_Inches() {
        assert compareInches(1.0, 1.0);
        System.out.println("PASS: UC2 Inches");
    }

    // ---------------- UC3 TESTS ----------------
    static void testUC3_SameUnit() {
        assert new QuantityLength(1.0, LengthUnit.FEET)
                .equals(new QuantityLength(1.0, LengthUnit.FEET));
        System.out.println("PASS: UC3 Same Unit");
    }

    static void testUC3_CrossUnit() {
        assert new QuantityLength(1.0, LengthUnit.FEET)
                .equals(new QuantityLength(12.0, LengthUnit.INCH));
        System.out.println("PASS: UC3 Cross Unit");
    }

    static void testUC3_DifferentValue() {
        assert !new QuantityLength(1.0, LengthUnit.FEET)
                .equals(new QuantityLength(2.0, LengthUnit.FEET));
        System.out.println("PASS: UC3 Different Value");
    }

    static void testUC3_NullComparison() {
        QuantityLength q = new QuantityLength(1.0, LengthUnit.FEET);
        assert !q.equals(null);
        System.out.println("PASS: UC3 Null Comparison");
    }

    static void testUC3_SameReference() {
        QuantityLength q = new QuantityLength(1.0, LengthUnit.FEET);
        assert q.equals(q);
        System.out.println("PASS: UC3 Same Reference");
    }
}

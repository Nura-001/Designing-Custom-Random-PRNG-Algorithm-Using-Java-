public class CustomPRNG {

    private static long seed = System.nanoTime();

    // Allow manual seed setting
    public static void setSeed(long s) {
        seed = s;
    }

    // Core PRNG logic
    private static long nextSeed() {
        seed ^= (seed << 13);
        seed ^= (seed >> 7);
        seed ^= (seed << 17);
        return seed & 0x7FFFFFFF;
    }

    // Generate random integer
    public static int randomInt(int bound) {
        return (int) (Math.abs(nextSeed()) % bound);
    }

    // Overloaded: random int with range
    public static int randomInt(int min, int max) {
        return min + randomInt(max - min + 1);
    }

    // Generate random double (0.0 to 1.0)
    public static double randomDouble() {
        return nextSeed() / (double) Integer.MAX_VALUE;
    }

    // Overloaded: random double in range
    public static double randomDouble(double min, double max) {
        return min + (randomDouble() * (max - min));
    }

    // Generate random float
    public static float randomFloat() {
        return (float) randomDouble();
    }

    // Mixed type generator
    public static Number randomMixed() {
        int choice = randomInt(3);

        if (choice == 0) {
            return randomInt(100);
        } else if (choice == 1) {
            return randomFloat();
        } else {
            return randomDouble();
        }
    }
}

public class PRNGDemo {

    public static void main(String[] args) {

        CustomPRNG.setSeed(123456);

        System.out.println("Random Integers:");
        System.out.println(CustomPRNG.randomInt(50));
        System.out.println(CustomPRNG.randomInt(10, 20));

        System.out.println("\nRandom Doubles:");
        System.out.println(CustomPRNG.randomDouble());
        System.out.println(CustomPRNG.randomDouble(5.5, 9.9));

        System.out.println("\nRandom Floats:");
        System.out.println(CustomPRNG.randomFloat());

        System.out.println("\nMixed Random Values:");
        for (int i = 0; i < 5; i++) {
            System.out.println(CustomPRNG.randomMixed());
        }
    }
}

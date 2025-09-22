public class ExpressionPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Expression, Statement & Block
         */

        // ===== EXPRESSIONS =====
        System.out.println("=== EXPRESSIONS ===");

        int a = 10;
        int b = 5;

        int sum = a + b;
        int product = a * b;
        boolean isGreater = a > b;
        String greeting = "Hello " + "World";
        double power = Math.pow(2, 3);

        System.out.println("Sum (a+b): " + sum);
        System.out.println("Product (a*b): " + product);
        System.out.println("Is a > b? " + isGreater);
        System.out.println("Greeting: " + greeting);
        System.out.println("2^3 using Math.pow: " + power);

        // ===== STATEMENTS =====
        System.out.println("\n=== STATEMENTS ===");

        int score;
        score = 85;

        if (score >= 60) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        for (int i = 1; i <= 3; i++) {
            System.out.println("Loop i = " + i);
        }

        // ===== BLOCKS =====
        System.out.println("\n=== BLOCKS ===");

        int x = 15;

        if (x > 10) {
            String category = "High";
            System.out.println("x = " + x + ", category = " + category);
        }

        for (int i = 1; i <= 3; i++) {
            int iteration = i;
            System.out.println("Iteration: " + iteration);
        }

        int outerVariable = 100;

        {
            int innerVariable = 50;
            System.out.println("Inside block → outerVariable: " + outerVariable + ", innerVariable: " + innerVariable);
            outerVariable += 25;
        }

        System.out.println("After block → outerVariable: " + outerVariable);
        // System.out.println(innerVariable); //  akan error kalau di-uncomment
    }
}

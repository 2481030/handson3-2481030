public class UnaryOperatorsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Unary Operators
         */

        // ===== OPERATOR INCREMENT DAN DECREMENT =====
        System.out.println("=== OPERATOR INCREMENT DAN DECREMENT ===");

        int counter = 5;

        System.out.println("Pre-increment (++counter): " + (++counter));
        System.out.println("Post-increment (counter++): " + (counter++));
        System.out.println("Nilai counter sekarang: " + counter);

        counter = 5;
        System.out.println("Pre-decrement (--counter): " + (--counter));
        System.out.println("Post-decrement (counter--): " + (counter--));
        System.out.println("Nilai counter sekarang: " + counter);

        // ===== PERILAKU PRE vs POST INCREMENT =====
        System.out.println("\n=== PERILAKU PRE vs POST INCREMENT ===");

        int a = 10, b = 10;
        int result1 = ++a;
        System.out.println("a setelah ++a: " + a + ", result1: " + result1);

        int result2 = b++;
        System.out.println("b setelah b++: " + b + ", result2: " + result2);

        // ===== PERILAKU PRE vs POST DECREMENT =====
        System.out.println("\n=== PERILAKU PRE vs POST DECREMENT ===");

        int x = 8, y = 8;
        System.out.println("Pre-decrement (--x): " + (--x));
        System.out.println("Nilai x sekarang: " + x);

        System.out.println("Post-decrement (y--): " + (y--));
        System.out.println("Nilai y sekarang: " + y);

        // ===== UNARY PLUS DAN MINUS =====
        System.out.println("\n=== UNARY PLUS DAN MINUS ===");

        int positive = 42;
        int negative = -positive;
        int backToPositive = -negative;
        int plusPositive = +positive;

        System.out.println("positive: " + positive);
        System.out.println("negative: " + negative);
        System.out.println("backToPositive: " + backToPositive);
        System.out.println("unary plus (+positive): " + plusPositive);

        // ===== OPERATOR BOOLEAN NOT =====
        System.out.println("\n=== OPERATOR BOOLEAN NOT ===");

        boolean isReady = true;
        boolean isNotReady = !isReady;

        System.out.println("isReady: " + isReady);
        System.out.println("isNotReady (!isReady): " + isNotReady);

        int angka = 7;
        boolean tidakNol = (angka != 0);
        System.out.println("Apakah angka tidak sama dengan 0? " + tidakNol);

        boolean doubleNot = !!isReady;
        System.out.println("!!isReady: " + doubleNot);

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        int attempts = 0;
        attempts++;
        System.out.println("Attempt: " + attempts);
        attempts++;
        System.out.println("Attempt: " + attempts);
        attempts++;
        System.out.println("Attempt: " + attempts);

        int lives = 3;
        lives--;
        System.out.println("Lives remaining: " + lives);
        lives--;
        System.out.println("Lives remaining: " + lives);
        lives--;
        System.out.println("Lives remaining: " + lives);

        int i = 1;
        while (i <= 5) {
            System.out.println("Loop counter i: " + i);
            i++;
        }

        int countdown = 3;
        while (countdown > 0) {
            System.out.println("Countdown: " + countdown);
            countdown--;
        }

        // ===== SKENARIO MENANTANG =====
        System.out.println("\n=== SKENARIO MENANTANG ===");

        int value = 5;
        int complex1 = value++ + ++value;
        System.out.println("Hasil (value++ + ++value): " + complex1);
        System.out.println("Nilai akhir value: " + value);

        value = 5;
        int complex2 = --value + value--;
        System.out.println("Hasil (--value + value--): " + complex2);
        System.out.println("Nilai akhir value: " + value);

        int score = 10;
        int max1 = Math.max(++score, 12);
        System.out.println("Math.max(++score, 12): " + max1 + ", score sekarang: " + score);

        score = 10;
        int max2 = Math.max(score++, 12);
        System.out.println("Math.max(score++, 12): " + max2 + ", score sekarang: " + score);
    }
}

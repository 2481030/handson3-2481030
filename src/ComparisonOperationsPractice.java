public class ComparisonOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Perbandingan
         */

        // ===== PERBANDINGAN NUMERIK DASAR =====
        System.out.println("=== PERBANDINGAN NUMERIK DASAR ===");

        int firstNum = 25, secondNum = 18;
        System.out.println("firstNum > secondNum : " + (firstNum > secondNum));
        System.out.println("firstNum < secondNum : " + (firstNum < secondNum));
        System.out.println("firstNum >= secondNum: " + (firstNum >= secondNum));
        System.out.println("firstNum <= secondNum: " + (firstNum <= secondNum));
        System.out.println("firstNum == secondNum: " + (firstNum == secondNum));
        System.out.println("firstNum != secondNum: " + (firstNum != secondNum));

        // ===== PERBANDINGAN FLOATING-POINT =====
        System.out.println("\n=== PERBANDINGAN FLOATING-POINT ===");

        double price1 = 19.99, price2 = 20.0;
        System.out.println("price1 < price2 : " + (price1 < price2));
        System.out.println("Selisih harga < 1.0 : " + (Math.abs(price1 - price2) < 1.0));

        double test1 = 0.1 + 0.2;
        double test2 = 0.3;
        System.out.println("0.1 + 0.2 == 0.3 ? " + (test1 == test2));
        System.out.println("Nilai sebenarnya test1: " + test1);

        // ===== PERBANDINGAN KARAKTER =====
        System.out.println("\n=== PERBANDINGAN KARAKTER ===");

        char letter1 = 'A', letter2 = 'B';
        System.out.println("A < B : " + (letter1 < letter2));
        System.out.println("a > A : " + ('a' > 'A'));
        char digit = '7';
        System.out.println("Apakah '7' digit? " + (digit >= '0' && digit <= '9'));

        // ===== PERBANDINGAN STRING =====
        System.out.println("\n=== PERBANDINGAN STRING ===");

        String name1 = "Java";
        String name2 = "Java";
        System.out.println("name1 == name2 : " + (name1 == name2));

        String name3 = new String("Java");
        System.out.println("name1 == name3 : " + (name1 == name3));
        System.out.println("name1.equals(name3) : " + name1.equals(name3));
        System.out.println("Case sensitive: " + name1.equals("java"));
        System.out.println("Case insensitive: " + name1.equalsIgnoreCase("java"));

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        int grade = 85, passingGrade = 60, honorRoll = 90;
        System.out.println("Apakah siswa lulus? " + (grade >= passingGrade));
        System.out.println("Apakah siswa honor roll? " + (grade >= honorRoll));

        int age = 17, drivingAge = 16, votingAge = 18, drinkingAge = 21;
        System.out.println("Boleh nyetir? " + (age >= drivingAge));
        System.out.println("Boleh memilih? " + (age >= votingAge));
        System.out.println("Boleh minum alkohol? " + (age >= drinkingAge));

        int originalPrice = 100, discountThreshold = 50, customerAge = 65, seniorAge = 60;
        boolean bulkDiscount = originalPrice > discountThreshold;
        boolean seniorDiscount = customerAge >= seniorAge;
        System.out.println("Diskon bulk? " + bulkDiscount);
        System.out.println("Diskon senior? " + seniorDiscount);
        System.out.println("Dapat diskon akhir? " + (bulkDiscount || seniorDiscount));

        // ===== PENGUJIAN BATAS =====
        System.out.println("\n=== PENGUJIAN BATAS ===");

        int score = 100;
        System.out.println("Score valid (0-100)? " + (score >= 0 && score <= 100));

        score = -1;
        System.out.println("Score -1 valid? " + (score >= 0 && score <= 100));
        score = 101;
        System.out.println("Score 101 valid? " + (score >= 0 && score <= 100));

        int suhu = 35;
        System.out.println("Suhu valid (-10 s/d 40)? " + (suhu >= -10 && suhu <= 40));

        // ===== KONDISI KOMPLEKS =====
        System.out.println("\n=== KONDISI KOMPLEKS ===");

        int height = 175, minHeight = 160, maxHeight = 200;
        System.out.println("Tinggi dalam rentang? " + (height >= minHeight && height <= maxHeight));

        int nilai = 85;
        if (nilai >= 90) {
            System.out.println("Nilai: A");
        } else if (nilai >= 80) {
            System.out.println("Nilai: B");
        } else if (nilai >= 70) {
            System.out.println("Nilai: C");
        } else if (nilai >= 60) {
            System.out.println("Nilai: D");
        } else {
            System.out.println("Nilai: F");
        }
    }
}

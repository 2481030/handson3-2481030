public class AugmentedAssignmentsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Augmented Assignment Operators
         */

        // ===== PENAMBAHAN (+=) =====
        System.out.println("=== PENAMBAHAN (+=) ===");

        int a = 10;
        a += 5; // sama dengan a = a + 5
        System.out.println("a setelah a += 5: " + a);

        // ===== PENGURANGAN (-=) =====
        System.out.println("\n=== PENGURANGAN (-=) ===");

        int b = 20;
        b -= 7; // sama dengan b = b - 7
        System.out.println("b setelah b -= 7: " + b);

        // ===== PERKALIAN (*=) =====
        System.out.println("\n=== PERKALIAN (*=) ===");

        int c = 4;
        c *= 6; // sama dengan c = c * 6
        System.out.println("c setelah c *= 6: " + c);

        // ===== PEMBAGIAN (/=) =====
        System.out.println("\n=== PEMBAGIAN (/=) ===");

        int d = 50;
        d /= 5; // sama dengan d = d / 5
        System.out.println("d setelah d /= 5: " + d);

        // ===== MODULUS (%=) =====
        System.out.println("\n=== MODULUS (%=) ===");

        int e = 29;
        e %= 4; // sama dengan e = e % 4
        System.out.println("e setelah e %= 4: " + e);

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        int totalSkor = 0;
        totalSkor += 10;
        System.out.println("Skor setelah tambah 10: " + totalSkor);
        totalSkor += 20;
        System.out.println("Skor setelah tambah 20: " + totalSkor);
        totalSkor -= 5;
        System.out.println("Skor setelah dikurangi 5: " + totalSkor);

        int uang = 100000;
        uang -= 25000; // bayar jajan
        System.out.println("Uang setelah jajan: " + uang);
        uang -= 30000; // bayar pulsa
        System.out.println("Uang setelah beli pulsa: " + uang);
        uang += 50000; // dapat bonus
        System.out.println("Uang setelah dapat bonus: " + uang);

        int hitung = 2;
        hitung *= 5;
        System.out.println("hitung setelah * 5: " + hitung);
        hitung /= 2;
        System.out.println("hitung setelah / 2: " + hitung);
        hitung %= 3;
        System.out.println("hitung setelah % 3: " + hitung);
    }
}

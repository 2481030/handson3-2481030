public class MathOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Matematika
         */

        // ===== OPERATOR ARITMATIKA DASAR =====
        System.out.println("=== OPERATOR ARITMATIKA DASAR ===");

        int num1 = 25, num2 = 4;

        int penjumlahan = num1 + num2;
        int pengurangan = num1 - num2;
        int perkalian = num1 * num2;
        int pembagian = num1 / num2; // integer division
        int modulus = num1 % num2;

        System.out.println("Penjumlahan: " + penjumlahan);
        System.out.println("Pengurangan: " + pengurangan);
        System.out.println("Perkalian: " + perkalian);
        System.out.println("Pembagian (integer): " + pembagian);
        System.out.println("Sisa bagi (modulus): " + modulus);

        // ===== PEMBAGIAN INTEGER VS FLOATING-POINT =====
        System.out.println("\n=== PEMBAGIAN INTEGER VS FLOATING-POINT ===");

        int intDiv = 17 / 5;
        double floatDiv1 = 17.0 / 5;
        double floatDiv2 = (double) 17 / 5;

        System.out.println("Pembagian integer (17/5): " + intDiv);
        System.out.println("Pembagian floating-point (17.0/5): " + floatDiv1);
        System.out.println("Pembagian dengan casting ((double)17/5): " + floatDiv2);

        // ===== KALKULASI PRAKTIS =====
        System.out.println("\n=== KALKULASI PRAKTIS ===");

        double panjang = 12.5, lebar = 8.3;
        double luas = panjang * lebar;
        double keliling = 2 * (panjang + lebar);

        double hargaBarang = 15.99;
        double totalHarga = 3 * hargaBarang * 1.08; // termasuk pajak 8%

        double celsius = 25;
        double fahrenheit = (celsius * 9 / 5) + 32;

        int hari = 50;
        int minggu = hari / 7;
        int sisaHari = hari % 7;

        System.out.println("Luas persegi panjang: " + luas);
        System.out.println("Keliling persegi panjang: " + keliling);
        System.out.println("Total harga 3 barang + pajak 8%: " + String.format("$%.2f", totalHarga));
        System.out.println("25 derajat Celsius = " + fahrenheit + " Fahrenheit");
        System.out.println("50 hari = " + minggu + " minggu penuh dan " + sisaHari + " hari sisa");

        // ===== KALKULASI KOMPLEKS =====
        System.out.println("\n=== KALKULASI KOMPLEKS ===");

        double kecepatan = 65.5, waktu = 2.75;
        double jarak = kecepatan * waktu;

        double pokok = 1000, sukuBunga = 0.05;
        int tahun = 3;
        double jumlah = pokok * Math.pow(1 + sukuBunga, tahun);

        int n1 = 85, n2 = 92, n3 = 78, n4 = 96, n5 = 88;
        double rataRata = (n1 + n2 + n3 + n4 + n5) / 5.0;

        System.out.println("Jarak (65.5 km/jam * 2.75 jam): " + jarak + " km");
        System.out.println("Bunga majemuk (1000 @5% selama 3 tahun): " + String.format("$%.2f", jumlah));
        System.out.println("Rata-rata nilai ujian: " + rataRata);
    }
}

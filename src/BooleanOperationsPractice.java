public class BooleanOperationsPractice {
    public static void main(String[] args) {

        // ===== OPERATOR BOOLEAN DASAR =====
        System.out.println("=== OPERATOR BOOLEAN DASAR ===");

        boolean isLoggedIn = true;
        boolean hasPermission = false;
        boolean canAccess = isLoggedIn && hasPermission;
        System.out.println("User bisa akses admin panel? " + canAccess);
        System.out.println("true && true = " + (true && true));
        System.out.println("true && false = " + (true && false));
        System.out.println("false && true = " + (false && true));
        System.out.println("false && false = " + (false && false));

        boolean isWeekend = false;
        boolean isHoliday = true;
        boolean isDayOff = isWeekend || isHoliday;
        System.out.println("\nHari libur? " + isDayOff);
        System.out.println("true || true = " + (true || true));
        System.out.println("true || false = " + (true || false));
        System.out.println("false || true = " + (false || true));
        System.out.println("false || false = " + (false || false));

        boolean isRaining = true;
        boolean isSunny = !isRaining;
        System.out.println("\nIs Raining: " + isRaining);
        System.out.println("Is Sunny (NOT): " + isSunny);
        System.out.println("Double NOT (!(!isRaining)) = " + (!(!isRaining)));
        System.out.println("!(5 > 3) = " + !(5 > 3));

        // ===== EKSPRESI BOOLEAN GABUNGAN =====
        System.out.println("\n=== EKSPRESI BOOLEAN GABUNGAN ===");
        boolean attendanceGood = true;
        boolean gradesHigh = false;
        boolean behaviorGood = true;

        boolean outstanding = attendanceGood && gradesHigh && behaviorGood;
        boolean memuaskan = attendanceGood && (gradesHigh || behaviorGood);
        boolean perluPerbaikan = !attendanceGood || !behaviorGood;

        System.out.println("Siswa Outstanding? " + outstanding);
        System.out.println("Siswa Memuaskan? " + memuaskan);
        System.out.println("Perlu Perbaikan? " + perluPerbaikan);

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");
        boolean hasKeyCard = true, knowsPassword = false, isAuthorizedTime = true, isEmergency = false;

        boolean normalAccess = hasKeyCard && knowsPassword && isAuthorizedTime;
        boolean emergencyAccess = isEmergency || (hasKeyCard && isAuthorizedTime);
        boolean deniedAccess = !(normalAccess || emergencyAccess);

        System.out.println("Normal Access: " + normalAccess);
        System.out.println("Emergency Access: " + emergencyAccess);
        System.out.println("Denied Access: " + deniedAccess);

        isRaining = false;
        boolean isSnowing = true;
        int temperature = -5;
        boolean isCloudy = true;

        boolean goodWeather = !isRaining && !isSnowing && temperature > 0;
        boolean needUmbrella = isRaining || (isCloudy && temperature > 20);
        boolean dangerousRoad = isSnowing || (isRaining && temperature < 5);

        System.out.println("\nCuaca bagus buat outdoor? " + goodWeather);
        System.out.println("Butuh payung? " + needUmbrella);
        System.out.println("Jalan berbahaya? " + dangerousRoad);

        // ===== EVALUASI SHORT-CIRCUIT =====
        System.out.println("\n=== EVALUASI SHORT-CIRCUIT ===");
        int a = 5, b = 0;
        boolean result1 = (b != 0) && (a / b > 2);
        boolean result2 = (b == 0) || (a / b > 2);

        System.out.println("Short-circuit AND (b != 0 && a/b>2): " + result1);
        System.out.println("Short-circuit OR (b == 0 || a/b>2): " + result2);

        boolean expensiveCheck1 = false, expensiveCheck2 = true;
        boolean scAnd = expensiveCheck1 && expensiveCheck2;
        boolean scOr = expensiveCheck2 || expensiveCheck1;

        System.out.println("\nShort-circuit AND: " + scAnd);
        System.out.println("Short-circuit OR: " + scOr);
    }
}

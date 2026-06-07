public class Main {


    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    public static void checkSumSign() {
        int a = 5;
        int b = -3;
        int sum = a + b;
        if (sum >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    public static void printColor() {
        int value = 50;
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value <= 100) {
            System.out.println("Жёлтый");
        } else {
            System.out.println("Зелёный");
        }
    }

    public static void compareNumbers() {
        int a = 7;
        int b = 12;
        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }

    public static boolean checkSumRange(int x, int y) {
        int sum = x + y;
        return sum >= 10 && sum <= 20;
    }

    public static void printSign(int number) {
        if (number >= 0) {
            System.out.println("Число положительное");
        } else {
            System.out.println("Число отрицательное");
        }
    }

    public static boolean isNegative(int number) {
        return number < 0;
    }

    public static void printStringMultipleTimes(String str, int times) {
        for (int i = 0; i < times; i++) {
            System.out.println(str);
        }
    }

    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        }
        if (year % 100 == 0) {
            return false;
        }
        return year % 4 == 0;
    }

    public static void invertArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = (arr[i] == 0) ? 1 : 0;
        }
    }

    public static int[] fillArray() {
        int[] arr = new int[100];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + 1;
        }
        return arr;
    }

    public static void multiplyLessThanSix(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 6) {
                arr[i] *= 2;
            }
        }
    }

    public static void fillDiagonal(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            matrix[i][i] = 1;           // главная диагональ
            matrix[i][n - 1 - i] = 1;   // побочная диагональ
        }
    }

    public static int[] createArray(int len, int initialValue) {
        int[] arr = new int[len];
        for (int i = 0; i < len; i++) {
            arr[i] = initialValue;
        }
        return arr;
    }

    public static void main(String[] args) {
        System.out.println("=== 1. printThreeWords ===");
        printThreeWords();

        System.out.println("\n=== 2. checkSumSign ===");
        checkSumSign();

        System.out.println("\n=== 3. printColor ===");
        printColor();

        System.out.println("\n=== 4. compareNumbers ===");
        compareNumbers();

        System.out.println("\n=== 5. checkSumRange ===");
        System.out.println("10 + 5 = " + checkSumRange(10, 5));   // true
        System.out.println("10 + 15 = " + checkSumRange(10, 15)); // false

        System.out.println("\n=== 6. printSign ===");
        printSign(5);
        printSign(-3);
        printSign(0);

        System.out.println("\n=== 7. isNegative ===");
        System.out.println("5 -> " + isNegative(5));   // false
        System.out.println("-3 -> " + isNegative(-3)); // true
        System.out.println("0 -> " + isNegative(0));   // false

        System.out.println("\n=== 8. printStringMultipleTimes ===");
        printStringMultipleTimes("Hello", 3);

        System.out.println("\n=== 9. isLeapYear ===");
        System.out.println("2020 -> " + isLeapYear(2020)); // true
        System.out.println("1900 -> " + isLeapYear(1900)); // false
        System.out.println("2000 -> " + isLeapYear(2000)); // true
        System.out.println("2023 -> " + isLeapYear(2023)); // false

        System.out.println("\n=== 10. invertArray ===");
        int[] binArr = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        System.out.print("До: ");
        for (int x : binArr) System.out.print(x + " ");
        invertArray(binArr);
        System.out.print("\nПосле: ");
        for (int x : binArr) System.out.print(x + " ");
        System.out.println();

        System.out.println("\n=== 11. fillArray ===");
        int[] filled = fillArray();
        System.out.print("Первые 10: ");
        for (int i = 0; i < 10; i++) System.out.print(filled[i] + " ");
        System.out.print("... Последние 5: ");
        for (int i = filled.length - 5; i < filled.length; i++) System.out.print(filled[i] + " ");
        System.out.println();

        System.out.println("\n=== 12. multiplyLessThanSix ===");
        int[] arr12 = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        System.out.print("До: ");
        for (int x : arr12) System.out.print(x + " ");
        multiplyLessThanSix(arr12);
        System.out.print("\nПосле: ");
        for (int x : arr12) System.out.print(x + " ");
        System.out.println();

        System.out.println("\n=== 13. fillDiagonal ===");
        int[][] matrix = new int[5][5];
        fillDiagonal(matrix);
        for (int[] row : matrix) {
            for (int val : row) System.out.print(val + " ");
            System.out.println();
        }

        System.out.println("\n=== 14. createArray ===");
        int[] arr14 = createArray(8, 20);
        for (int x : arr14) System.out.print(x + " ");
        System.out.println();
    }
}
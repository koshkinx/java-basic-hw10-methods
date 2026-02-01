package app;

public class Main {

    public static void main(String[] args) {


        printSquare(5);


        double volume = cylinderVolume(3.5, 10.0);
        System.out.println(
                "\nОб'єм циліндра з радіусом 3.5 і висотою 10.0 дорівнює " + volume
        );


        int[] arr = {10, 20, 30, 40, 50};
        int sum = sumArray(arr);
        System.out.println(
                "\nМасив чисел: 10 20 30 40 50"
        );
        System.out.println(
                "Сума всіх елементів масиву дорівнює " + sum
        );


        String text = "Hello, World!";
        String reversed = reverseString(text);
        System.out.println(
                "\nРядок: " + text
        );
        System.out.println(
                "Рядок в зворотньому порядку: " + reversed
        );


        int a = 2;
        int b = 3;
        int powerResult = power(a, b);
        System.out.println(
                "\nРезультат " + a + "^" + b + " дорівнює " + powerResult
        );


        int n = 4;
        String line = "Java програмування";
        System.out.println();
        printTextNTimes(n, line);
    }

    //================= Methods =================//


    public static void printSquare(int x) {
        System.out.println("Квадрат числа " + x + " дорівнює " + (x * x));
    }


    public static double cylinderVolume(double radius, double height) {
        return Math.PI * radius * radius * height;
    }


    public static int sumArray(int[] array) {
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }
        return sum;
    }


    public static String reverseString(String str) {
        String result = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            result += str.charAt(i);
        }
        return result;
    }


    public static int power(int a, int b) {
        int result = 1;
        for (int i = 0; i < b; i++) {
            result *= a;
        }
        return result;
    }


    public static void printTextNTimes(int n, String text) {
        for (int i = 0; i < n; i++) {
            System.out.println(text);
        }
    }
}

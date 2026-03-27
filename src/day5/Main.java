package day5;

public class Main {

    static class MathUtils {

        private MathUtils() {}

        public static boolean isEven(int n) {
            return n % 2 == 0;
        }

        public static long factorial(int n) {
            if (n < 0) return -1;
            long result = 1;
            for (int i = 1; i <= n; i++) {
                result *= i;
            }
            return result;
        }

        public static int max(int a, int b) {
            return a > b ? a : b;
        }
    }

    public static void main(String[] args) {

        System.out.println(MathUtils.isEven(4));
        System.out.println(MathUtils.factorial(5));
        System.out.println(MathUtils.max(10, 20));
    }
}

public class FactorialRecursion {

    public static long factorial(int n) {

        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers.");
        }

        if (n == 0) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        System.out.println("Factorial of 5: " + factorial(5));
        System.out.println("Factorial of 0: " + factorial(0));

//        // to test negative case:
//         System.out.println("Factorial of -3: " + factorial(-3));
//        try {
//            System.out.println("Factorial of -3: " + factorial(-3));
//        } catch (IllegalArgumentException e) {
//            System.out.println("Error: " + e.getMessage());
//        }
//        }
    }
}

/*
 * Week 6 - Solutions
 * Teden 6 - Resitve
 */
public class TasksSolved {

    public static void main(String[] args) {

        // ===== Part A: Numbers / Stevila =====
        System.out.println("--- Task 1: countDigits ---");
        System.out.println(countDigits(0));     // Expected: 1
        System.out.println(countDigits(7));     // Expected: 1
        System.out.println(countDigits(4096));  // Expected: 4

        System.out.println("\n--- Task 2: sumEvenUpTo ---");
        System.out.println(sumEvenUpTo(6));     // Expected: 12
        System.out.println(sumEvenUpTo(7));     // Expected: 12
        System.out.println(sumEvenUpTo(1));     // Expected: 0


        // ===== Part B: Strings / Nizi =====
        System.out.println("\n--- Task 3: reverseString ---");
        System.out.println(reverseString("java"));  // Expected: avaj
        System.out.println(reverseString("hello")); // Expected: olleh
        System.out.println(reverseString("a"));     // Expected: a

        System.out.println("\n--- Task 4: removeChar ---");
        System.out.println(removeChar("banana", 'a'));      // Expected: bnn
        System.out.println(removeChar("programming", 'm')); // Expected: prograing
        System.out.println(removeChar("hello", 'z'));       // Expected: hello


        // ===== Part C: Arrays / Tabele =====
        System.out.println("\n--- Task 5: sumArray ---");
        System.out.println(sumArray(new int[]{2, 5, 3, 1}, 0)); // Expected: 11
        System.out.println(sumArray(new int[]{10, -4, 7}, 0));  // Expected: 13
        System.out.println(sumArray(new int[]{}, 0));           // Expected: 0


        // ===== Part D: Branching Recursion / Vejasta rekurzija =====
        System.out.println("\n--- Task 6: climbStairs ---");
        System.out.println(climbStairs(1)); // Expected: 1
        System.out.println(climbStairs(2)); // Expected: 2
        System.out.println(climbStairs(3)); // Expected: 4
        System.out.println(climbStairs(4)); // Expected: 7
    }

    /**
     * Task 1: Recursively count digits in non-negative integer n.
     */
    public static int countDigits(int n) {
        if (n < 10) {
            return 1;
        }
        return 1 + countDigits(n / 10);
    }

    /**
     * Task 2: Recursively return the sum of all even integers from 0 up to n.
     */
    public static int sumEvenUpTo(int n) {
        if (n <= 0) {
            return 0;
        }
        if (n % 2 != 0) {
            return sumEvenUpTo(n - 1);
        }
        return n + sumEvenUpTo(n - 2);
    }

    /**
     * Task 3: Recursively return the reversed version of string s.
     */
    public static String reverseString(String s) {
        if (s.length() <= 1) {
            return s;
        }
        return reverseString(s.substring(1)) + s.charAt(0);
    }

    /**
     * Task 4: Recursively return string s with all occurrences of character c removed.
     */
    public static String removeChar(String s, char c) {
        if (s.isEmpty()) {
            return "";
        }
        String rest = removeChar(s.substring(1), c);
        if (s.charAt(0) == c) {
            return rest;
        }
        return s.charAt(0) + rest;
    }

    /**
     * Task 5: Recursively return the sum of elements in arr starting from index.
     */
    public static int sumArray(int[] arr, int index) {
        if (index >= arr.length) {
            return 0;
        }
        return arr[index] + sumArray(arr, index + 1);
    }

    /**
     * Task 6: Recursively count distinct ways to climb n stairs taking 1, 2, or 3 stairs at a time.
     */
    public static int climbStairs(int n) {
        if (n == 0) {
            return 1;
        }
        if (n < 0) {
            return 0;
        }
        return climbStairs(n - 1) + climbStairs(n - 2) + climbStairs(n - 3);
    }
}

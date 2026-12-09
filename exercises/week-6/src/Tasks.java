/*
 * Week 6 - Tasks
 * Teden 6 - Naloge
 *
 * Topics / Teme:
 *  - Simple recursion on numbers
 *      (preprosta rekurzija na stevilih)
 *  - Simple recursion on Strings
 *      (preprosta rekurzija na nizih)
 *  - Recursion on arrays
 *      (rekurzija na tabelah)
 *  - Branching recursion (step counting)
 *      (vejasta rekurzija - stetje nacinov)
 *
 * IMPORTANT / POMEMBNO:
 * Solve every task using RECURSION only (no for, while, or do-while loops).
 * Resi vse naloge izkljucno z REKURZIJO (brez zank for, while, do-while).
 *
 * Fill in every method marked with TODO, then run main to check your output.
 * Dopolni vse metode oznacene s TODO in pozeni main, da preveris izpis.
 * Solutions / Resitve: TasksSolved.java
 */
public class Tasks {

    public static void main(String[] args) {

        // ===== Part A: Numbers / Stevila =====
        System.out.println("--- Task 1: countDigits ---");
        System.out.println(countDigits(0));     // Expected: 1
        System.out.println(countDigits(7));     // Expected: 1
        System.out.println(countDigits(4096));  // Expected: 4

        System.out.println("\n--- Task 2: sumEvenUpTo ---");
        System.out.println(sumEvenUpTo(6));     // Expected: 12 (2 + 4 + 6)
        System.out.println(sumEvenUpTo(7));     // Expected: 12 (2 + 4 + 6)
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
        System.out.println(climbStairs(2)); // Expected: 2 ([1+1], [2])
        System.out.println(climbStairs(3)); // Expected: 4 ([1+1+1], [1+2], [2+1], [3])
        System.out.println(climbStairs(4)); // Expected: 7
    }

    /**
     * Task 1: Recursively count how many digits non-negative integer n has.
     * countDigits(0) -> 1
     * countDigits(4096) -> 4
     */
    public static int countDigits(int n) {
        // TODO
        return 0;
    }

    /**
     * Task 2: Recursively return the sum of all even integers from 0 up to n (n >= 0).
     * sumEvenUpTo(6) -> 12
     * sumEvenUpTo(7) -> 12
     */
    public static int sumEvenUpTo(int n) {
        // TODO
        return 0;
    }

    /**
     * Task 3: Recursively return the reversed version of string s.
     * reverseString("java") -> "avaj"
     * reverseString("") -> ""
     */
    public static String reverseString(String s) {
        // TODO
        return "";
    }

    /**
     * Task 4: Recursively return string s with all occurrences of character c removed.
     * removeChar("banana", 'a') -> "bnn"
     * removeChar("hello", 'z') -> "hello"
     */
    public static String removeChar(String s, char c) {
        // TODO
        return "";
    }

    /**
     * Task 5: Recursively return the sum of elements in arr starting from 'index'.
     * sumArray({2, 5, 3, 1}, 0) -> 11
     * sumArray({}, 0) -> 0
     */
    public static int sumArray(int[] arr, int index) {
        // TODO
        return 0;
    }

    /**
     * Task 6: A staircase has n stairs. In each move, you can climb 1, 2, or 3 stairs.
     * Recursively return how many distinct ways you can reach the top (n stairs).
     * climbStairs(2) -> 2
     * climbStairs(3) -> 4
     * climbStairs(4) -> 7
     */
    public static int climbStairs(int n) {
        // TODO
        return 0;
    }
}

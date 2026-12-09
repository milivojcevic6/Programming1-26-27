import java.util.Arrays;

/*
 * Week 5 - Tasks
 * Teden 5 - Naloge
 *
 * Topics / Teme:
 *  - Character inspection and counting
 *      (pregled in stetje znakov)
 *  - Substrings, slicing, and index searches
 *      (podnizi, rezanje in iskanje indeksov)
 *  - String transformations and formatting
 *      (pretvorbe in oblikovanje nizov)
 *  - String comparisons and anagram detection
 *      (primerjava nizov in preverjanje anagramov)
 *
 * Fill in every method marked with TODO, then run main to check your output.
 * Dopolni vse metode oznacene s TODO in pozeni main, da preveris izpis.
 * Solutions / Resitve: TasksSolved.java
 */
public class Tasks {

    public static void main(String[] args) {

        // ===== Part A: Inspection & Counting / Pregled in stetje =====
        System.out.println("--- Task 1: countDigits ---");
        System.out.println(countDigits("Room 404 on floor 2")); // Expected: 4
        System.out.println(countDigits("Hello World!"));        // Expected: 0
        System.out.println(countDigits("2026-11-20"));          // Expected: 8

        System.out.println("\n--- Task 2: isAllLetters ---");
        System.out.println(isAllLetters("Java"));     // Expected: true
        System.out.println(isAllLetters("Java 21"));  // Expected: false
        System.out.println(isAllLetters("UPFAMNIT")); // Expected: true
        System.out.println(isAllLetters(""));         // Expected: false

        System.out.println("\n--- Task 3: countWords ---");
        System.out.println(countWords("Java is fun"));              // Expected: 3
        System.out.println(countWords("   hello    world  "));      // Expected: 2
        System.out.println(countWords("Single"));                   // Expected: 1
        System.out.println(countWords("     "));                    // Expected: 0


        // ===== Part B: Substrings & Slicing / Podnizi in rezanje =====
        System.out.println("\n--- Task 4: extractBetween ---");
        System.out.println(extractBetween("Order [9842] confirmed", '[', ']')); // Expected: 9842
        System.out.println(extractBetween("user(bogdan) login", '(', ')'));     // Expected: bogdan
        System.out.println(extractBetween("no brackets here", '<', '>'));       // Expected: 
        System.out.println(extractBetween("wrong ]order[ test", '[', ']'));     // Expected: 

        System.out.println("\n--- Task 5: commonPrefix ---");
        System.out.println(commonPrefix("flower", "flight"));       // Expected: fl
        System.out.println(commonPrefix("interview", "integrate")); // Expected: inte
        System.out.println(commonPrefix("dog", "racecar"));         // Expected: 

        System.out.println("\n--- Task 6: maskCreditCard ---");
        System.out.println(maskCreditCard("1234567890123456")); // Expected: ************3456
        System.out.println(maskCreditCard("55551234"));         // Expected: ****1234
        System.out.println(maskCreditCard("1234"));             // Expected: 1234
        System.out.println(maskCreditCard("99"));               // Expected: 99


        // ===== Part C: Transformations / Pretvorbe =====
        System.out.println("\n--- Task 7: capitalizeWords ---");
        System.out.println(capitalizeWords("java PROGRAMMING language")); // Expected: Java Programming Language
        System.out.println(capitalizeWords("hELLO wORLD"));               // Expected: Hello World
        System.out.println(capitalizeWords("famnit"));                    // Expected: Famnit

        System.out.println("\n--- Task 8: removeConsecutiveDuplicates ---");
        System.out.println(removeConsecutiveDuplicates("aaabbcddd")); // Expected: abcd
        System.out.println(removeConsecutiveDuplicates("hello!!"));   // Expected: helo!
        System.out.println(removeConsecutiveDuplicates("a"));         // Expected: a
        System.out.println(removeConsecutiveDuplicates(""));          // Expected: 

        System.out.println("\n--- Task 9: caesarCipher ---");
        System.out.println(caesarCipher("abc", 2));       // Expected: cde
        System.out.println(caesarCipher("XYZ 123!", 3));  // Expected: ABC 123!
        System.out.println(caesarCipher("Hello, World!", 5)); // Expected: Mjqqt, Btwqi!
        System.out.println(caesarCipher("Java", 0));      // Expected: Java


        // ===== Part D: Comparison & Anagrams / Primerjava in anagrami =====
        System.out.println("\n--- Task 10: isAnagram ---");
        System.out.println(isAnagram("listen", "silent"));         // Expected: true
        System.out.println(isAnagram("Dormitory", "dirty room"));  // Expected: true
        System.out.println(isAnagram("hello", "world"));           // Expected: false
        System.out.println(isAnagram("abc", "ab"));                // Expected: false
    }

    /**
     * Task 1: Return the count of numeric digit characters ('0'-'9') in s.
     * countDigits("Room 404 on floor 2") -> 4
     * countDigits("Hello") -> 0
     */
    public static int countDigits(String s) {
        // TODO
        return 0;
    }

    /**
     * Task 2: Return true if s contains only alphabetic letters (a-z, A-Z) and is not empty.
     * Return false if s is empty or contains spaces, digits, or symbols.
     * isAllLetters("Java") -> true
     * isAllLetters("Java 21") -> false
     * isAllLetters("") -> false
     */
    public static boolean isAllLetters(String s) {
        // TODO
        return false;
    }

    /**
     * Task 3: Return the number of words in s separated by one or more spaces.
     * Ignore leading and trailing spaces. If s has no words, return 0.
     * countWords("Java is fun") -> 3
     * countWords("   hello    world  ") -> 2
     * countWords("   ") -> 0
     */
    public static int countWords(String s) {
        // TODO
        return 0;
    }

    /**
     * Task 4: Return the substring between the first occurrence of startChar
     * and the subsequent occurrence of endChar.
     * If either delimiter is missing or endChar appears before startChar, return "".
     * extractBetween("Order [9842] confirmed", '[', ']') -> "9842"
     * extractBetween("user(bogdan", '(', ')') -> ""
     */
    public static String extractBetween(String s, char startChar, char endChar) {
        // TODO
        return "";
    }

    /**
     * Task 5: Return the longest common prefix shared by strings a and b.
     * If they do not share any starting character, return "".
     * commonPrefix("flower", "flight") -> "fl"
     * commonPrefix("interview", "integrate") -> "inte"
     * commonPrefix("dog", "racecar") -> ""
     */
    public static String commonPrefix(String a, String b) {
        // TODO
        return "";
    }

    /**
     * Task 6: Return a string where all characters except the last 4 are replaced with '*'.
     * If the string has 4 or fewer characters, return it unchanged.
     * maskCreditCard("1234567890123456") -> "************3456"
     * maskCreditCard("1234") -> "1234"
     */
    public static String maskCreditCard(String cardNumber) {
        // TODO
        return "";
    }

    /**
     * Task 7: Return a new string where the first letter of each word is uppercase
     * and the rest of each word is lowercase. Words are separated by single spaces.
     * capitalizeWords("java PROGRAMMING language") -> "Java Programming Language"
     * capitalizeWords("hELLO wORLD") -> "Hello World"
     */
    public static String capitalizeWords(String s) {
        // TODO
        return "";
    }

    /**
     * Task 8: Return a new string where consecutive duplicate characters are collapsed to one.
     * removeConsecutiveDuplicates("aaabbcddd") -> "abcd"
     * removeConsecutiveDuplicates("hello!!") -> "helo!"
     */
    public static String removeConsecutiveDuplicates(String s) {
        // TODO
        return "";
    }

    /**
     * Task 9: Encrypt the string by shifting every letter (a-z, A-Z) forward by 'shift' positions.
     * Wrap around from 'z' to 'a' (and 'Z' to 'A'). Keep non-letters unchanged. Assume shift >= 0.
     * caesarCipher("abc", 2) -> "cde"
     * caesarCipher("XYZ 123!", 3) -> "ABC 123!"
     */
    public static String caesarCipher(String s, int shift) {
        // TODO
        return "";
    }

    /**
     * Task 10: Return true if s1 and s2 are anagrams (contain identical letters in any order),
     * ignoring case and spaces. Return false otherwise.
     * isAnagram("listen", "silent") -> true
     * isAnagram("Dormitory", "dirty room") -> true
     * isAnagram("hello", "world") -> false
     */
    public static boolean isAnagram(String s1, String s2) {
        // TODO
        return false;
    }
}

import java.util.Arrays;

/*
 * Week 5 - Solutions
 * Teden 5 - Resitve
 */
public class TasksSolved {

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
     */
    public static int countDigits(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                count++;
            }
        }
        return count;
    }

    /**
     * Task 2: Return true if s contains only alphabetic letters (a-z, A-Z) and is not empty.
     */
    public static boolean isAllLetters(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            boolean isLower = (c >= 'a' && c <= 'z');
            boolean isUpper = (c >= 'A' && c <= 'Z');
            if (!isLower && !isUpper) {
                return false;
            }
        }
        return true;
    }

    /**
     * Task 3: Return the number of words in s separated by one or more spaces.
     */
    public static int countWords(String s) {
        if (s == null) {
            return 0;
        }
        String trimmed = s.trim();
        if (trimmed.isEmpty()) {
            return 0;
        }
        // Split on one or more whitespace characters
        String[] words = trimmed.split("\\s+");
        return words.length;
    }

    /**
     * Task 4: Return the substring between the first occurrence of startChar
     * and the subsequent occurrence of endChar.
     */
    public static String extractBetween(String s, char startChar, char endChar) {
        int start = s.indexOf(startChar);
        if (start == -1) {
            return "";
        }
        int end = s.indexOf(endChar, start + 1);
        if (end == -1) {
            return "";
        }
        return s.substring(start + 1, end);
    }

    /**
     * Task 5: Return the longest common prefix shared by strings a and b.
     */
    public static String commonPrefix(String a, String b) {
        int minLength = Math.min(a.length(), b.length());
        int i = 0;
        while (i < minLength && a.charAt(i) == b.charAt(i)) {
            i++;
        }
        return a.substring(0, i);
    }

    /**
     * Task 6: Return a string where all characters except the last 4 are replaced with '*'.
     */
    public static String maskCreditCard(String cardNumber) {
        if (cardNumber == null || cardNumber.length() <= 4) {
            return cardNumber;
        }
        int maskLength = cardNumber.length() - 4;
        return "*".repeat(maskLength) + cardNumber.substring(maskLength);
    }

    /**
     * Task 7: Return a new string where the first letter of each word is uppercase
     * and the rest of each word is lowercase.
     */
    public static String capitalizeWords(String s) {
        if (s == null || s.isEmpty()) {
            return s;
        }
        String[] words = s.split(" ");
        for (int i = 0; i < words.length; i++) {
            if (!words[i].isEmpty()) {
                String first = words[i].substring(0, 1).toUpperCase();
                String rest = words[i].substring(1).toLowerCase();
                words[i] = first + rest;
            }
        }
        return String.join(" ", words);
    }

    /**
     * Task 8: Return a new string where consecutive duplicate characters are collapsed to one.
     */
    public static String removeConsecutiveDuplicates(String s) {
        if (s == null || s.length() <= 1) {
            return s;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (i == 0 || s.charAt(i) != s.charAt(i - 1)) {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }

    /**
     * Task 9: Encrypt the string by shifting every letter (a-z, A-Z) forward by 'shift' positions.
     */
    public static String caesarCipher(String s, int shift) {
        if (s == null) {
            return null;
        }
        int sNorm = shift % 26;
        if (sNorm < 0) {
            sNorm += 26;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'a' && c <= 'z') {
                sb.append((char) ('a' + (c - 'a' + sNorm) % 26));
            } else if (c >= 'A' && c <= 'Z') {
                sb.append((char) ('A' + (c - 'A' + sNorm) % 26));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /**
     * Task 10: Return true if s1 and s2 are anagrams, ignoring case and spaces.
     */
    public static boolean isAnagram(String s1, String s2) {
        if (s1 == null || s2 == null) {
            return false;
        }
        String clean1 = s1.toLowerCase().replace(" ", "");
        String clean2 = s2.toLowerCase().replace(" ", "");
        if (clean1.length() != clean2.length()) {
            return false;
        }
        char[] chars1 = clean1.toCharArray();
        char[] chars2 = clean2.toCharArray();
        Arrays.sort(chars1);
        Arrays.sort(chars2);
        return Arrays.equals(chars1, chars2);
    }
}

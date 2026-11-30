public class Helper {
    public static void makeSteps(int stepsLeft){
        System.out.println("Making step! Steps left " + stepsLeft);
        if(stepsLeft <= 1) System.out.println("DONE!");
        else {
            // recursive call
            makeSteps(stepsLeft - 1);
        }

        // iterative solution
//        for (int i = 0; i < stepsLeft; i++) {
//            System.out.println("Making step!");
//        }
    }

    public static int sumToN(int n){
        // we want to sum numbers from 1 to N
        // base step/ stopping condition
        if(n == 1) return 1;
        //recursive step
        else return sumToN(n-1) + n;
    }

    // factorial 4! = 1*2*3*4 = 4*3!
    // 3! = 1*2*3 = 3 * 2!
    // 2! = 1*2 = 2 * 1!
    // 1! = 1
    // 0! = 1

    public static long factorial(int n){
        // iteratively
//        long result = 1;
//        for (int i = 1; i <= n; i++) {
//            result *= i;
//        }
//        return result;

        // recursive solution
        // base case
        if(n <= 1) return 1;
        else return factorial(n-1) * n;
    }

    // palindrome - racecar, kayak, anavolimilovana
    // recursive solution
    public static boolean isPalindrome(String s){
        System.out.println("Current string: " + s);
        // ""
        if(s.length() != 0) System.out.println("Comparing first and last letter: " +
                s.charAt(0) + ", " + s.charAt(s.length()-1));

        // base case
        if(s.length() <= 1) return true; // it is a palindrome
        else if( s.charAt(0) != s.charAt(s.length()-1)) return false;
        // recursive step
        else return isPalindrome(s.substring(1, s.length()-1)); // [1,s.length()-1)
    }


    // Fibonacci sequence
    // 1 1 2 3 5 8 13 21 34
    public static long fibonacci(int n){
        // return fibonacci number at index n
        // base step
        if(n <= 1) return n;
        // recursive formula
        else return fibonacci(n-1) + fibonacci(n-2);
    }

    static long [] memo = new long [100000]; // if we know n then len is n+1
    // default value for long -> 0 {0,0,0,0,0,0,0....0}
    public static long fibonacciMemoization(int n){
        // return fibonacci number at index n
        // base step
        if(n <= 1) return n;
            // recursive formula
        if(memo[n] != 0) return memo[n]; // return already calculated value

        memo[n] = fibonacciMemoization(n-1) + fibonacciMemoization(n-2);

        return memo[n];
    }

    public static int frogJumping(int rocks, int maxJump){
        // rocks - how many rocks left
        // maxJump - how far frog can jump at the time

        // base steps
        if(rocks == 0) return 1; // valid path (frog is on the other side)
        if(rocks < 0) return 0; // invalid path (we jumped too far, missed the shore)

        int ways = 0;

        for (int i = 1; i <= maxJump; i++) {
            ways += frogJumping(rocks - i, maxJump);
        }

        return ways;
    }
}

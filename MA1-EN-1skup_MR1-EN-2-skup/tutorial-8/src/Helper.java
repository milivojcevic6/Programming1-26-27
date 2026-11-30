public class Helper {
    public static void hi(){
        System.out.println("Hi!");
        hi();
    }

    public static void step(int stepsLeft){
        System.out.println("Making a step. Steps left: "+ stepsLeft);
        // base case
        if (stepsLeft == 1) System.out.println("Done! No more steps left!");
        else step(stepsLeft-1);
    }

    // sum up to n
    public static int sumUpTnN(int n){
        // iteratively - loops
//        int sum = 0;
//        for (int i = 1; i <= n; i++) {
//            sum+= i;
//        }
//        return sum;

        // recursive solution
        // base step
        if(n == 1) return 1;

        // recursive step
        return sumUpTnN(n-1) + n;

    }

    // factorial
    // 4! = 1*2*3*4
    // n! = n * (n-1)! - recursive step
    // 1! = 0! = 1 - base case
    public static long factorial(int n) {
        if(n <= 1) return 1;
        return n * factorial(n-1);
    }

    // palindrome - kayak, tacocat, racecar, anavolimilovana
    public static boolean isPalindrome(String s){
        s = s.toLowerCase();// kAyaK != kayak

        System.out.println("Current s: " + s);
        if(s.length() <= 1) return true; // "" "a" are always palindromes

        if(s.charAt(0) != s.charAt(s.length()-1)) return false;

        return isPalindrome(s.substring(1, s.length()-1));
        // run it on substring without first and last letter
    }

    // Fibonacci
    // fibonacci sequence: 1 1 2 3 5 8 13 21 34 55 ...

    // fib(n) = fib(n-1) + fib(n-2)
    // fib(0) = 0
    // fib(1) = 1

    public static long fibonacci(int n){
        if(n <= 1) return n;
        return fibonacci(n-1) + fibonacci(n-2);
    }

    static long [] memo = new long[100000]; // n+1

    public static long fibonacciMemo(int n){
        if(n <= 1) return n;

        // check if already calculated
        if(memo[n] != 0) return memo[n];

        memo[n] = fibonacciMemo(n-1) + fibonacciMemo(n-2);

        return memo[n];
    }

    public static int frogJumping(int rocks, int maxJump){
        // base steps
        if(rocks == 0) return 1; // valid path - we came to the other side
        if(rocks < 0) return 0; // invalid path - we jumped too far and went into another river

        int totalWays = 0;

        for (int jumpSize = 1; jumpSize <= maxJump; jumpSize++) {
            totalWays += frogJumping(rocks - jumpSize, maxJump);
        }

        return totalWays;


    }
    public static void hanoiTower(int nDisks, char from, char interTower, char to){
        //base case
        if(nDisks == 1) {
            System.out.println("Move disk 1 from " + from + " to " + to);
        }else{
            // step 1: move n-1 disks from "from" to "inter" (using "to" as helper)
            hanoiTower(nDisks - 1, from, to, interTower);
            // step 2: move largest disk from "from" to "to"
            System.out.println("Move disk " + nDisks + " from  " + from + " to " +to);
            // step 3: move n-1 disks from "inter" to "to" (using from as helper)
            hanoiTower(nDisks-1, interTower, from, to);
        }


    }


}

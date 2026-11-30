public class Helper {
    public static void printHi(){
        System.out.println("Hi!");
        // recursive call
        printHi();
    }

    public static void makeStep(int steps){
        // base step
        // stopping condition
        if(steps < 1) System.out.println("DONE!");
        else {
            System.out.println("Making a step!");
            // recursive call
            makeStep(steps-1);
        }
    }

    // calculate sum from 1 to n recursively
    public static int sum(int n){
        // iteratively - with loops
//        int sum = 0;
//        for (int i = 1; i <= n; i++) {
//            sum+=i;
//        }
//        return sum;
        // recursive solution
        // sum(n) = sum(n-1) + n
        //...
        // sum(3) = 1 + 2 + 3 = sum(2) + 3
        // sum(2) = 1 + 2 = sum(1) + 2
        // sum(1) = 1 -> base case

        //base
        if(n == 1) return 1;
        // recursive formula
        return sum(n-1) + n;
    }

    // factorial
    // 3! = 1*2*3
    // 2! = 1*2
    // 1! = 0! = 1 -> base case
    // formula: n! = (n-1)! * n
    public static long factorial(int n){
        //base case
        if(n <= 1) return 1;
        // recursive formula
        return factorial(n-1) * n;
    }

    // check if palindrome recursively
    // ana
    // kayak
    // anavolimilovana

    public static boolean isPalindrome(String s){
        // transform to upper/lower case
        s = s.toLowerCase();
        System.out.println("Current string: " + s);
        // base case
        if(s.length() <= 1) return true; // "a" and "" are always palindromes

        System.out.println("Comparing: " + s.charAt(0) + ", " + s.charAt(s.length()-1));
        // compare first and last letter in a string
        if(s.charAt(0) != s.charAt(s.length()-1)) {

            return false;
        }

        // return same function on substring (smaller subproblem)
        return isPalindrome(s.substring(1,s.length()-1)); // [1,len-1)
    }

    // FIBONACCI
    // sequence
    //  0 1 1 2 3 5 8 13 21 ...
    // base step -> fib(0) = 0 fib(1) = 1
    // formula: fib(n) = fib(n-1) + fib(n-2)

    public static long fibonacci(int n){
        // base case
        if(n <= 1) return n;
        // recursive step
        return fibonacci(n-1) + fibonacci(n-2);
    }

    public static long [] memory = new long[100000];

    public static long fibonacciMemoization(int n){
        // base case
        if(n <= 1) return n;

        // check if already calculated
        if(memory[n] != 0) return memory[n];

        // if not calculated then calculate it once and store in array
        // recursive step
        memory[n] = fibonacciMemoization(n-1) + fibonacciMemoization(n-2);

        return memory[n];
    }

    // frog jumping over rocks to cross river
    // number of rocks given
    // maxJump givem (e.g. maxJum 3 allows jumps of size 1 2 3)
    // the goal is to cross the river (to reach the other shore)
    // return number of possible ways
    // from(rocks = 4, maxJump = 2)
    // 1111, 211, 121, 112, 22 -> 5
    // from(rocks = 4, maxJump = 3)
    // 1111, 211, 121, 112, 22, 13, 31 -> 7

    public static int frogJumping(int rocks, int maxJump){
        // base cases
        if(rocks == 0) return 1; // valid path found (we landed on another shore)
        if(rocks < 0) return 0; // invalid path (we jumped too far)

        int ways = 0;
        for (int currentJumpSize = 1; currentJumpSize <= maxJump; currentJumpSize++) {
            ways += frogJumping(rocks - currentJumpSize,maxJump);
        }

        return ways;
    }

    public static void hanoiTowers(int nDisks, char from, char spareTower, char to){
        // base
        if(nDisks == 1) {
            System.out.println("Move disk 1 from " + from + " to " + to);
        }else{
            // Step 1: Move n-1 disks from "from" to "spare" (using "to" as spare tower (helper tower))
            hanoiTowers(nDisks-1, from, to, spareTower);
            // Step 2: move the single largest disk from "from" to "to"
            System.out.println("Move disk " + nDisks + " from " + from + " to " + to);
            // Step 3: move n-1 disks from spare to final destination
            hanoiTowers(nDisks - 1, spareTower, from, to);
        }

    }

}

import java.util.Locale;

public class Helper {
    public static void printHi(){
        System.out.println("HI!");
        printHi();
    }

    public static void makeSteps(int stepsLeft){
        // base case/stopping condition
        if(stepsLeft == 0) System.out.println("DONE! No more steps left!");
        // recursive step
        else {
            System.out.println("Making a step!");
            makeSteps(stepsLeft-1);
        }
    }

    // sum numbers from 1 to n
    public static int sum(int n){
        // iterative solution (with loops)
//        int sum = 0;
//        for (int i = 1; i <= n; i++) {
//            sum += i;
//        }
//        return sum;
        // sum(n) = sum(n-1) + n -> recursive formula
        // ...
        // sum(4) = 1 + 2 + 3 + 4 = sum(3) + 4
        // sum(3) = 1 + 2 + 3 = sum(2) + 3
        // sum(2) = 1 + 2 = sum(1) + 2
        // sum(1) = 1 -> base case

        //base step
        if(n == 1) return 1;
        return sum(n-1) + n;
    }

    /*
     Example:
     sum(3)
     sum(3) = sum(2) + 3
     sum(2) = sum(1) + 2
     sum(1) = 1

     Going back up:
     sum(2) = 1 + 2 = 3
     sum(3) = 3 + 3 = 6
    */

    // factorial
    // n! = (n-1)! * n
    // 4! = 1*2*3*4
    // 3! = 1*2*3
    // 2! = 1*2
    // 1! = 1 -> base case
    // 0! = 1 -> base case

    public static int factorial(int n){
        // base step
        if(n <= 1) return 1;
        // recursive call
        return factorial(n-1) * n;
//        int result = 1;
//        for (int i = 1; i <= n; i++) {
//            result *= i;
//        }
    }

    /*
     Example:
     factorial(5)
       5 * factorial(4)
           4 * factorial(3)
               3 * factorial(2)
                   2 * factorial(1)
                        = 1

     Going back up:
     factorial(1) = 1
     factorial(2) = 2
     factorial(3) = 6
     factorial(4) = 24
     factorial(5) = 120
    */

    // PALINDROME
    // anavolimilovana
    // kayak

    public static boolean isPalindrome(String s){
        // transform to upper or lower case
        s = s.toLowerCase();

        System.out.println("Current string: " + s);
        // base case
        if(s.length() <= 1) return true; // "a" and "" are always palindromes

        System.out.println("Comparing " + s.charAt(0) + ", " + s.charAt(s.length()-1));
        // compare first and last character
        if(s.charAt(0) != s.charAt(s.length()-1))  return false;

        // check the substring
        return isPalindrome(s.substring(1,s.length()-1)); // [1,s.length()-1) -> [1,s.length()-2]
    }

    // FIBONACCI
    // sequence: 0 1 1 2 3 5 8 13 21 34 55 ...
    // index:    0 1 2 3 4 5 6 7  8  9  10
    // base step = fib(0) = 0 and fib(1) = 1
    // fib(n) = fib(n-1) + fib(n-2)
    // n is index in sequence

    public static long fibonacci(int n){
        // base case
        if(n <= 1) return n;
        // recursive step
        return fibonacci(n-1) + fibonacci(n-2);
    }

    /*
     Example:
     fibonacci(3)
        fibonacci(2)
            fibonacci(1) = 1
            fibonacci(0) = 0
            => 1 + 0 = 1
        fibonacci(1) = 1
        => 1 + 1 = 2

     Complexity: O(2^n)
     (Many repeated computations; memoization can fix this.)
    */

    static long [] memory = new long[100000]; // n-1 if n known

    public static long fibonacciMemoization(int n){
        // base case
        if(n <= 1) return n;

        // check if fib(n) already calculated
        // if not we calculate
        if(memory[n] == 0) memory[n] =
                fibonacciMemoization(n-1) + fibonacciMemoization(n-2);
        return memory[n];
    }

    // frog jumping
    // frog jumps over rocks to cross the river
    // number of rocks is given as well as maxJump
    // goal is to get to the other shore (it can also jump too far and miss)
    // at the end count all possible ways to cross
    // from with 4 rocks and maxJump 2
    // 1111, 121, 211, 112, 22 -> 5
    // from with 4 rocks and maxJump 3
    // 1111, 121, 211, 112, 22, 31, 13 -> 7

    public static int frogJumping(int rocks, int maxJump){
        // base cases
        if(rocks == 0) return 1; // we found legal path
        if(rocks < 0) return 0; // illegal path (we missed the shore) jumped too far
        int ways = 0;
        // call function with all possible jump sizes
        for (int currentJumpSize = 1; currentJumpSize <= maxJump; currentJumpSize++) {
            ways += frogJumping(rocks - currentJumpSize, maxJump);
        }
        return ways;
    }

    /*
     frogJumping(3, 2)
          ├── jump 1 → frogJumping(2, 2)
          │            ├── jump 1 → frogJumping(1, 2)
          │            │            ├── jump 1 → frogJumping(0, 2) = 1
          │            │            └── jump 2 → frogJumping(-1, 2) = 0
          │            │            (total for frogJumping(1, 2) = 1 + 0 = 1)
          │            └── jump 2 → frogJumping(0, 2) = 1
          │            (total for frogJumping(2, 2) = 1 + 1 = 2)
          └── jump 2 → frogJumping(1, 2)
                       ├── jump 1 → frogJumping(0, 2) = 1
                       └── jump 2 → frogJumping(-1, 2) = 0
                       (total for frogJumping(1, 2) = 1)
     (total for frogJumping(3, 2) = 2 + 1 = 3)
    */

    public static void hanoiTowers(int nDisks, char startTower, char helpingTower, char finalTower){
        // base case
        // single disk to move
        if(nDisks == 1) System.out.println("Move disk 1 from " + startTower + " to " + finalTower);
        else{
            // step 1: move n-1 disks from startTower to helpingTower (using final tower as helping)
            hanoiTowers(nDisks - 1,  startTower, finalTower, helpingTower);
            // step 2: move single largest disk from startTower to finalTower
            System.out.println("Move disk "+ nDisks + " from " +
                    startTower + " to " + finalTower);
            // step 3: move n-1 disks from helpingTower to finalTower (using startTower as a helping)
            hanoiTowers(nDisks - 1,  helpingTower, startTower, finalTower);
        }
    }

    /*
     Example flow for hanoiTowers(3, A, B, C):

     Move 2 disks from A → B
        Move 1 disk A → C
        Move 2nd disk A → B
        Move 1 disk C → B

     Move disk 3 A → C

     Move 2 disks from B → C
        Move 1 disk B → A
        Move 2nd disk B → C
        Move 1 disk A → C
    */

}

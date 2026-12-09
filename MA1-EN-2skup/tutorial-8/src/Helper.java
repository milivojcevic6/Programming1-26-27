import java.util.Locale;

public class Helper {
    public static void printHi(){
        System.out.println("Hi!");
        printHi();
    }

    public static void step(int numOfSteps){
        // stopping condition/base case
        if(numOfSteps <= 0){
            System.out.printf("DONE!");
        }else {
            System.out.println("Making a step. Steps remaining: " + (numOfSteps - 1));
            // recursive call / recursive step
            step(numOfSteps - 1);
        }
    }

    // sum from 1 to n recursively
    public static int sum(int n){
        // iterative solution - with loops
//        int sum = 0;
//        for (int i = 1; i <= n; i++) {
//            sum += i;
//        }
//
//        return sum;

        // recursive solution
        // base case
        if(n == 1) return 1;
        // recursive step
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
    // 4! = 4*3*2*1
    // 3! = 3*2*1
    // 2! = 2*1
    // 1! = 1
    // 0! = 1
    // n! = (n-1)! * n
    public static long factorial(int n){
        // base case
        if(n <= 1) return 1;
        // recursive formula
        return factorial(n-1) * n;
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

    // Palindrome
    public static boolean isPalindrome(String s){
        // transform s to lowercase
        s = s.toLowerCase();

        System.out.println("Current string: " + s);

        // base case
        if(s.length() <= 1) return true;
        // compare first and last char in current string
        if(s.charAt(0) != s.charAt(s.length() - 1)) return false;

        return isPalindrome(s.substring(1, s.length()-1));
    }


    // FIBONACCI - guy with a sequence
    //0 1 1 2 3 5 8 13 21 34 55 ...


    public static long fibonacci(int n){
        // base case
        if(n <= 1) return n; // fib(0) = 0 fib(1) = 1
        // recursive call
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

    // memoization - dynamic programming
    static long [] memory = new long[100000];

    public static long fibonacciMemoization(int n){
        // base case
        if(n <= 1) return n; // fib(0) = 0 fib(1) = 1

        // check if already calculated
        if(memory[n] != 0){
            // it means it was calculated already since default value is 0
            return memory[n];
        }

        // calculate and store in memory array
        memory[n] = fibonacciMemoization(n-1) + fibonacciMemoization(n-2);
        return memory[n];
    }

    // frog is jumping over the rivers
    // it has rocks to jump on
    // max jump is max size of jump (e.g 1 2 3)
    // we need to calculate how many way exist for this frog to cross the river
    public static int frogJumping(int rocks, int maxJump){
        // base cases
        if(rocks == 0) return 1; // legal path found
        if(rocks < 0) return 0; // illegal path (we missed the shore)

        int ways = 0;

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

    // towers of Hanoi
    // A B C tower
    public static void hanoiTowers(int nDiscs, char from, char inter, char to){
        // base case
        if(nDiscs==1){
            System.out.println("Move disk 1 from " + from + " to " + to);
        }else {
            // Step 1: Move top n-disks to spare/inter tower 'from' to 'inter'
            hanoiTowers(nDiscs - 1, from, to, inter);
            // Step 2: Move the biggest disk from 'from' to 'to'
            System.out.println("Move disk " + nDiscs + " from " + from + " to " + to);
            //Step 3: move n-1 discs from 'inter' to 'to'
            hanoiTowers(nDiscs - 1, inter, from, to);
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

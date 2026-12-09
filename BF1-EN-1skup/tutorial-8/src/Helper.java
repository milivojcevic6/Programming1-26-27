public class Helper {
    public static void printHi(){
        System.out.println("Hi!");
        printHi();
    }

    public static void makeSteps(int stepsLeft){
        // base case
        // stopping condition
        if(stepsLeft == 0) System.out.println("DONE! No more steps!");
        else {
            System.out.println("Making a step!");
            makeSteps(stepsLeft - 1);
        }
    }

    // sum numbers from 1 to n
    public static int sum(int n){
        // iterative way - with loops
//        int sum = 0;
//        for (int i = 1; i <= n; i++) {
//            sum+=i;
//        }
//
//        return sum;

        // recursive way
        // sum(n) = sum(n-1) + n -> recursive formula
        //...
        // sum(4) = 1 + 2 + 3 + 4 = sum(3) + 4
        // sum(3) = 1 + 2 + 3 = sum(2) + 3
        // sum(2) = 1 + 2 = sum(1) + 2
        // sum(1) = 1 -> base case/stopping condition

        // base case
        if(n == 1) return 1;
        else return sum(n-1) + n;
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
    // 4! = 1*2*3*4
    // 3! = 1*2*3
    // 2! = 1*2
    // 1! = 1 = 0! -> base
    // n! = (n-1)! * n -> formula

    public static long factorial(int n){
        // base case
        if(n <= 1) return 1;
        return factorial(n-1) * n;
//        int result = 1;
//        for (int i = 1; i <= n; i++) {
//            result *= i;
//        }
//        return result;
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
    // recursively
    // kayak

    public static boolean isPalindrome(String s){
        s = s.toLowerCase();
        // base case
        System.out.println("Current string: " + s);
        if(s.length() <= 1) return true;

        System.out.println("Comparing: " + s.charAt(0) + ", " + s.charAt(s.length()-1));
        // check if first and last letter are the same
        if(s.charAt(0) != s.charAt(s.length()-1)) return false;

        // recursive call
        return isPalindrome(s.substring(1,s.length()-1)); // [1,s.len-1) -> [1,s.len-2]
    }

    // FIBONACCI
    // sequence: 0 1 1 2 3 5 8 13 21 34 55 ...
//  INDEXES:     0 1 2 3 4 5 6 7 8
    // fib(n) = fib(n-1) + fib(n-2)

    // returns fibonacci number at index n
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

    public static long [] memory = new long[1000000]; // 0,0,0,0,0,0,0,0...

    public static long fibonacciMemoization(int n){
        // base case
        if(n <= 1) return n;

        // check if already calculated
        if(memory[n] != 0)  {
            return memory[n];
        }
        memory[n] = fibonacciMemoization(n-1) + fibonacciMemoization(n-2);
        return memory[n];
    }

    // frog jumping over river from rock to rock
    // it needs to cross the river
    // number of rocks and max jump are defined
    // if it jumps too far it ends up in another river
    // rocks = 4 maxJump = 2
    // 1111, 211, 121, 112, 22 -> 5
    // rocks = 4 maxJump = 3
    // 1111, 211, 121, 112, 22, 31, 13 -> 7

    public static int frogJumping(int rocks, int maxJump){
        // base case
        if(rocks == 0) return 1; // we found legal path
        if(rocks < 0) return 0; // we found illegal path (we jumped too far)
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

    // TOWERS OF HANOI
    public static void hanoiTowers(int nDisks, char from, char helperTower, char to){
        if(nDisks == 1){
            System.out.println("Move disk 1 from " + from + " to " + to);
        }else{
            // step1: move n-1 disks from "from" to "helperTower" (using to as helper)
            hanoiTowers(nDisks - 1, from, to,helperTower);
            // step2: move single largest disk from "from" to "to"
            System.out.println("Move disk " + nDisks + " from " + from + " to " + to);
            // step3: move n-1 from helperTower to "to" (using from as a helper)
            hanoiTowers(nDisks - 1, helperTower,from,to);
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

import java.util.Locale;

public class Helper {
    public static void printHi(){
        System.out.println("Hi!");
        // recursive call
        printHi();
    }
    public static void step(int stepsLeft){
        // base case/stopping condition
        if(stepsLeft == 0){
            System.out.println("Done! We reached our destination!");
        }else{
            System.out.println("Making a step! Remaining steps: " + stepsLeft);
            // recursive step
            step(stepsLeft - 1);
        }
    }

    // sum numbers 1 up to n
    public static int sumUpToN(int n){
        // iteratively - with loops
//        int sum = 0;
//        for (int i = 1; i <= n; i++) {
//            sum += i;
//        }
//        return sum;

        // recursive solution
        //base step
        if(n == 1) return 1;
        else return sumUpToN(n-1) + n;
    }

    /*
     Example:
     sumUpToN(3)
     sumUpToN(3) = sumUpToN(2) + 3
     sumUpToN(2) = sumUpToN(1) + 2
     sumUpToN(1) = 1

     Going back up:
     sumUpToN(2) = 1 + 2 = 3
     sumUpToN(3) = 3 + 3 = 6
    */

    // factorial
    // n! = n * (n-1)! = 1*2*3*4...*n
    // 1!=0!=1

    public static long factorial(int n){
        // base step
        if(n <= 1) return 1; // given to us by the formula
        else return factorial(n-1) * n;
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

    // palindromes
    public static boolean isPalindrome(String s){
        s = s.toLowerCase();
        System.out.println("Current string: " + s);
        if(s.length() <= 1) return true; // "" and "a" must be a palindrome
        else if(s.charAt(0) != s.charAt(s.length()-1)) return false;
        else return isPalindrome(s.substring(1,s.length()-1)); // [1,s.length()-1)
    }

    // Fibonacci
    // fibonacci sequence: 1 1 2 3 5 8 13 21 34 55

    public static long fibonacci(int n){
        // base step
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

    // memoization - calculate each thing only once
    static long [] memory = new long[10000]; // n+1 if we now n
    // default value for long is 0
    //{0,0,0,0,0,...,0}
    public static long fibonacciMemoization(int n){
        // base step
        if(n <= 1) return n;
        // check if already calculated
        if(memory[n] != 0) return memory[n];
        // recursive step
        memory[n] = fibonacciMemoization(n-1) + fibonacciMemoization(n-2);
        return memory[n];
    }

    public static int frogJumping(int rocks, int maxJump){
        // base cases
        if(rocks == 0) return 1; // we are at the shore 0 rocks left
        if(rocks < 0) return 0; // we jumped too far and missed the other shore

        int ways = 0;

        for (int sizeOfJump = 1; sizeOfJump <= maxJump; sizeOfJump++) {
            ways += frogJumping(rocks - sizeOfJump, maxJump);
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


    // Hanoi Towers
    public static void doHanoiTower(int nDisks, char from, char to, char sparePillar){
        // base case
        if(nDisks == 1) {
            System.out.println("Move 1 disk from "+ from + " to " + to);
            return;
        }
        // we need to move n-1 disks to spare pillar in order to have just 1 at the bottom and move it to final location
        doHanoiTower(nDisks-1, from, sparePillar, to);

        // move last disk to desired location
        System.out.println("Moving disk " + nDisks + " from " + from + " to " + to);

        doHanoiTower(nDisks-1, sparePillar, to, from);

    }

    /*
     Example flow for doHanoiTower(3, A, C, B):  (from=A, to=C, spare=B)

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

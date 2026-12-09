import java.util.Locale;

public class Helper {
    public static void hi(){
        System.out.println("Hi!");

        // recursive call
        hi();
    }

    public static void step(int stepsLeft){
        System.out.println("Making a step! Steps left: "+ stepsLeft);
        // base case
        if(stepsLeft == 1) System.out.println("Done!");
        else {
            step(stepsLeft - 1); // to make 4 steps we need to make 3 steps first and so on
        }
    }

    public static int sumToN(int n){
        // 1 + 2 + 3 + ... + n
        // iterative way - loops
//        int sum = 0;
//
//        for (int i = 1; i <= n; i++) {
//            sum += i;
//        }
//        return sum;

        // recursive way
        //base step
        if(n == 1) return 1;
        // recursive step
        return sumToN(n-1) + n;
    }

    /*
     Example:
     sumToN(3)
     sumToN(3) = sumToN(2) + 3
     sumToN(2) = sumToN(1) + 2
     sumToN(1) = 1

     Going back up:
     sumToN(2) = 1 + 2 = 3
     sumToN(3) = 3 + 3 = 6
    */

    // factorial
    // 4! = 1 * 2 *3 *4
    // n! = n * (n-1)!
    // 1! = 0! = 1
    public static long factorial(int n){
        // base step
        if(n <= 1) return 1;
        // recursive step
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

    // palindrome recursively
    public static boolean isPalindrome(String s){
        s = s.toLowerCase();
        System.out.println("Current string: " + s);
        // base case "" "a"
        if(s.length() <= 1) return true;
        // compare 1st and last letter
        else if (s.charAt(0) != s.charAt(s.length()-1)) {
            return false;
        }
        else{
            // kayak
            // aya
            // y
            // remove first and last letter
            return isPalindrome(s.substring(1,s.length()-1)); // [1,s.len - 1)
        }
    }

    // Fibonacci
    // fibonacci sequence: 0 1 1 2 3 5 8 13 21 34 55 89
    public static long fibonacci(int n){
        // base case
        if(n <= 1) return n;
        // recursive step
        else return fibonacci(n-1) + fibonacci(n-2);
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

    static long [] memory = new long[100000]; // n+1
    // defualt value is 0
    // {0,0,0,0...0}

    public static long fibonacciMemoization(int n){
        // base case
        if(n <= 1) return n;

        else if(memory[n] != 0) return memory[n]; // if we calculated it just return
        //caluculate only once
        else {
            memory[n] = fibonacciMemoization(n-1) + fibonacciMemoization(n-2);
        }
        // recursive step
        return  memory[n];
    }

    // frog that jumps on rocks to go to the other side of river
    // it has max jump parameter which tells us how big jump can be

    public static int frogJump(int rocks, int maxJump){
        // base cases
        // legal path - we end up on the other side
        if(rocks == 0) return 1;
        // illegal path - we missed the shore and ended up in another river
        if(rocks < 0) return 0;

        int totalWays = 0;

        for (int jumpSize = 1; jumpSize <= maxJump; jumpSize++) {
            totalWays += frogJump(rocks - jumpSize,maxJump);
        }

        return totalWays;
    }

    /*
     frogJump(3, 2)
          ├── jump 1 → frogJump(2, 2)
          │            ├── jump 1 → frogJump(1, 2)
          │            │            ├── jump 1 → frogJump(0, 2) = 1
          │            │            └── jump 2 → frogJump(-1, 2) = 0
          │            │            (total for frogJump(1, 2) = 1 + 0 = 1)
          │            └── jump 2 → frogJump(0, 2) = 1
          │            (total for frogJump(2, 2) = 1 + 1 = 2)
          └── jump 2 → frogJump(1, 2)
                       ├── jump 1 → frogJump(0, 2) = 1
                       └── jump 2 → frogJump(-1, 2) = 0
                       (total for frogJump(1, 2) = 1)
     (total for frogJump(3, 2) = 2 + 1 = 3)
    */

    public static void hanoiTower(int nDiscs, char from, char interTower, char to){
        // base case 1 disk left (just move it)
        if(nDiscs == 1){
            System.out.println("Move disk 1 from " + from + " to " + to);

        }else {
            // Step1: move n-1 disks from "from" to "interTower"
            hanoiTower(nDiscs - 1, from, to, interTower);
            // Step2: move single largest disk from "from" to "to"
            System.out.println("Move disk " + nDiscs + " from " + from + " to " + to);
            // Step3: move n-1 disks from inter to "to"
            hanoiTower(nDiscs - 1, interTower, from, to);
        }
    }

    /*
     Example flow for hanoiTower(3, A, B, C):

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

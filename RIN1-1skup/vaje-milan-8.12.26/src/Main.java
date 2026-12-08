public class Main {

    static void main(String[] args) {

        System.out.println(sumI(6));
        System.out.println(sumR(6));
        System.out.println(fakulteta(6));
        System.out.println(fib(10));

        System.out.println("Count digits");
        System.out.println(digitCount(987654));
        System.out.println(digitCount(-987654));

        System.out.println("Sum of digits");
        System.out.println(digitSum(126589));
        System.out.println(digitSum(9999));
    }


    private static int sumI( int n ){

        int res=0;

        for (int i = 0; i <= n; i++ )
            res += i;

        return res;
    }

    private static int sumR( int n){

        if (n==0)
            return 0;

        return n + sumR(n - 1);
    }

    private static int fakulteta(int n){

        if (n == 0)
            return 1;

//        return n *  sumR(n-1);
        return n *  fakulteta(n-1);

    }

    private static int fib( int x ){

//        System.out.println("testing for x: " + x);
        if ( x==1 || x==2 )
            return 1;

        return fib(x-2) + fib(x-1);

    }

    private static int digitCount(int m){

        // checking for negatives
        if ( m < 0 )
            m = -m;

        if ( m < 10 )
            return 1;

        return 1 + digitCount(m/10);
    }


    // focusing only on non-negative numbers
    private static int digitSum(int m){

        if ( m < 10 )
            return m;

        return (m % 10) + digitSum(m/10);
    }


}

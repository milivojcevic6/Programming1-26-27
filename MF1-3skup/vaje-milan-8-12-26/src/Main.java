public class Main {






    static void main() {
        System.out.println(fakulteta(10));      // ctrl + d
        System.out.println(fakulteta(6));

        System.out.println(sum(10));

        System.out.println(fibI(13));
//        System.out.println(fibI(7));         / ctrl + /

        System.out.println(fib(13));

        System.out.println( digitSum(2345));
        System.out.println( digitSum(1234568));
    }


    public static int fakulteta( int n ){

        if ( n == 0 )
            return 1;


        return n * fakulteta(n-1);
    }

    private static int sum( int n ){

        if (n == 0)
            return 0;

        return n + sum( n - 1);

    }

    private static int fibI( int n ){

        int [] niz = new int[n+1];
        niz[1] = 1;
        niz[2] = 1;

        for (int i = 3; i < niz.length ; i++ ){
            niz[i] = niz[i-2]+niz[i-1];
        }

        return niz[n];

    }

    private static int fib( int n ){

        if ( n == 1 || n ==2 )      // n < 3
            return 1;

        return fib(n-2) + fibI( n - 1 );
    }

    private static int digitSum( int x ){

        if ( x < 10 )
            return x;

        return x % 10 + digitSum(x / 10);
    }





}

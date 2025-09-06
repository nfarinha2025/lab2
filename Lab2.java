// Lab2.java
// Nathan Farinha
// September 5, 2025
// calculates primes using Sieve of Eratosthenes
// demonstrates command line arguments and methods
// *** add answers to performance questions here ***

public class Lab2 {

    public static void main(String[] args) {
        int num;

        if (args.length > 0) {
            num = Integer.parseInt(args[0]);
            System.out.println("N = " + num);
        } else {
            num = 1000;
            System.out.println("Missing argument");
        }
        //call showPrimes
        showPrimes( num );
    }

    public static void showPrimes(int N) {
        if (N < 2) {
            System.out.println("No primes to show.");
            return;
        }

        boolean[] isPrime = new boolean[N + 1];
        isPrime[0] = false;
        isPrime[1] = false;

        for (int i = 2; i <= N; i++) {
            isPrime[i] = true;
        }

        for (int i = 2; i * i <= N; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= N; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        for (int i = 2; i <= N; i++) {
            if (isPrime[i]) {
                System.out.println(i);
            }
        }
    }
}



// 1. 997

// 2. Printing each number makes the program slower because showing things on the screen takes time.
//    Skipping printing, the computer can focus just on finding primes, which is much faster.
//    So, printing is slower, and no printing is faster.

// 3. The program gets slower and uses more memory as it tries to find bigger primes.
//    Eventually, it runs out of space or takes too long.
/**
 * Entry point run from the command line and by the Jenkins job.
 * Experiment 2, Task 6 - Jenkins integration with Git (SCM).
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("  NumberUtils - DevOps Experiment 2");
        System.out.println("  Jenkins + Git (SCM) integration");
        System.out.println("==========================================");

        System.out.println("factorial(10) = " + NumberUtils.factorial(10));
        System.out.println("fibonacci(15) = " + NumberUtils.fibonacci(15));
        System.out.println("gcd(48, 18)   = " + NumberUtils.gcd(48, 18));
        System.out.println("lcm(4, 6)     = " + NumberUtils.lcm(4, 6));

        System.out.print("primes < 30   =");
        for (int i = 2; i < 30; i++) {
            if (NumberUtils.isPrime(i)) System.out.print(" " + i);
        }
        System.out.println();
        System.out.println("==========================================");

        int failures = SelfTest.run();
        if (failures > 0) {
            System.out.println("BUILD SHOULD FAIL: " + failures + " test(s) failed");
            System.exit(1);
        }
        System.out.println("Program finished successfully.");
    }
}

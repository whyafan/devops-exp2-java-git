/**
 * Plain-Java assertions so the Jenkins job also verifies the program,
 * not just runs it. Returns the number of failed checks.
 */
public class SelfTest {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean ok) {
        if (ok) {
            passed++;
            System.out.println("  [PASS] " + name);
        } else {
            failed++;
            System.out.println("  [FAIL] " + name);
        }
    }

    public static int run() {
        passed = 0;
        failed = 0;
        System.out.println();
        System.out.println("--- Running self tests ---");

        check("factorial(0) == 1", NumberUtils.factorial(0) == 1);
        check("factorial(5) == 120", NumberUtils.factorial(5) == 120);
        check("fibonacci(0) == 0", NumberUtils.fibonacci(0) == 0);
        check("fibonacci(10) == 55", NumberUtils.fibonacci(10) == 55);
        check("isPrime(29) is true", NumberUtils.isPrime(29));
        check("isPrime(1) is false", !NumberUtils.isPrime(1));
        check("gcd(48, 18) == 6", NumberUtils.gcd(48, 18) == 6);

        check("lcm(4, 6) == 12", NumberUtils.lcm(4, 6) == 12);
        check("lcm(0, 5) == 0", NumberUtils.lcm(0, 5) == 0);

        boolean threw = false;
        try {
            NumberUtils.factorial(-1);
        } catch (IllegalArgumentException e) {
            threw = true;
        }
        check("factorial(-1) throws", threw);

        System.out.println("Result: " + passed + " passed, " + failed + " failed");
        return failed;
    }
}


public class Prime {

    //isPrime method to check if a number is prime or not
    public static boolean isPrime(int n) {
        if (n == 2) {
            return true;
        }
        if (n < 2) {
            return false;
        }

        for (int i = 2; i < Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;

    }

//prime Range
    public static void primeRange(int n) {
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                System.out.println(i);
            }
        }
    }

    public static void main(String[] args) {

        boolean result = isPrime(5);
        System.out.println(result);
        primeRange(10);

    }
}

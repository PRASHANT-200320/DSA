
public class Factorial {

//Factorial of number with loop
    public static int factorial(int n) {
        if (n == 0) {
            return 1;
        }
        int fac = 1;
        for (int i = 1; i <= n; i++) {
            fac = fac * i;
        }
        return fac;
    }


//Binomial Coefficient
    public static int binomialCoefficient(int n, int r) {

        int nfac = factorial(n);
        int rfac = factorial(r);
        int nrfac = factorial(n - r);

        int ncr = nfac / (rfac * nrfac);
        return ncr;

    }

    public static void main(String[] args) {

        // int f = factorial(5);
        // int binomial = binomialCoefficient(5, 2);
        

    }
}

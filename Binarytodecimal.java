
public class Binarytodecimal {

// Function to convert binary to decimal
    public static int binaryToDecimal(int n) {

        int pow = 0;
        int ans = 0;
        while (n > 0) {
            int rem = n % 10;

            ans = ans + rem * (int) Math.pow(2, pow);
            pow++;
            n = n / 10;

        }

        return ans;
    }

//decimal to binary
    public static int DecimalToBinary(int n) {

        int ans = 0;
        int pow = 0;
        while (n > 0) {
            int rem = n % 2;
            ans = ans + rem * (int) Math.pow(10, pow);
            n = n / 2;
            pow++;
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(binaryToDecimal(1010));
        System.err.println("-----------------------------");
        System.out.println(DecimalToBinary(10));
    }
}

package FunctionRecursion;

public class Sumdigit {
    public static int sumdigit(int n) {

        if (n == 0) {
            return 0;
        }
        return (n % 10) + sumdigit(n / 10);
    }
    public static void main(String[] args) {
        int n = 12345;
        int res = sumdigit(n);
        System.out.println("Sum of digits: " + res);
    }
}
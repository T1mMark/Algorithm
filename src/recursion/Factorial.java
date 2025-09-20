package recursion;

public class Factorial {

    public static void main(String[] args) {
        System.out.println(factorial(4));
    }
    // fact(4)
    // 4 * fact(3) return 3 = 4 * 6 = 24
    // 3 * fact(2) return 2 = 6
    // 2 * fact(1) return 1
    // fac(1) = return 1;

    //1 * 2 * 3
    private static int factorial(int n) {
        if (n == 1){
            return 1;
        }
        return n * factorial(n-1);
    }
}

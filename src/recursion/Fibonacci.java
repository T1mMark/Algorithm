package recursion;

import java.util.Scanner;

public class Fibonacci {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Fib number " + n + ": " + fibonacci(n));
    }

    public static int fibonacci(int n) {
        if(n <= 0){
            System.out.println("Invalid input, n must be greater than zero");
            return -1;
        } else if(n == 1){
            return 0;
        } else if(n == 2){
            return 1;
        } else {
            return fibonacci(n-1) + fibonacci(n-2);
        }
    }
  // 1
  // 0
}

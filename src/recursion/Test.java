package recursion;

public class Test {

    public static void main(String[] args) {
        counter(3);
    }
    //inside stack
    //counter(3) -> counter(2) -> counter(1)

    //counter{3} done fourth
    //counter{2} done third
    //counter{1} done seconds
    //counter{0} done first

    private static void counter(int n){
        if (n == 0)
            return;
        System.out.println(n);
        counter(n-1); // 3,2,1
    }



}

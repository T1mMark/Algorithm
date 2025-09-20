package cycle;

import java.util.Scanner;

public class CycleEX {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Для конца ввода, наберите - стоп");
        while (!"стоп".equals(sc.nextLine())){
            System.out.println("Очередной повтор цикл");

        }
        System.out.println("Конец Цикла");
    }
}

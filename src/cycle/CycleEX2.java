package cycle;

import java.util.Scanner;

public class CycleEX2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Для конца ввода, наберите - стоп");
        do {
            System.out.println("Очередной повтор цикл");

        }
        while (!"стоп".equals(sc.nextLine()));
        System.out.println("Конец Цикла");
    }
}

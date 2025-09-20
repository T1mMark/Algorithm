package tasks;

import java.util.Arrays;

public class BSearch {

    public static void main(String[] args) {

        String[] names = {"Alice", "Bob", "Charlie", "David", "Emma", "Frank", "Grace", "Henry",
                "Ivy", "Jack", "Kevin", "Linda", "Michael", "Nancy", "Olivia", "Peter",
                "Quincy", "Rachel", "Samuel", "Tina", "Ursula", "Victor", "Wendy",
                "Xander", "Yvonne", "Zack", "Adam", "Eve"};

        String targetName = "Zack";
        Arrays.sort(names);
        int index = binarySearch(names, targetName);
        if (index != -1) {
            System.out.println("Имя \"" + targetName + "\" найдено в позиции " + index);
        } else {
            System.out.println("Имя \"" + targetName + "\" не найдено в списке.");
        }



    }

    static int binarySearch(String[] arr, String key) {
        int low = 0;

        int high = arr.length - 1;


        while (low <= high){
            int mid = (low + high) / 2;
            int compare = arr[mid].compareTo(key);
            if (compare == 0){
                return mid;
            }
            if (compare < 0){
                low = mid + 1;
            }else if (compare > 0){
                high = mid - 1;
            }
        }
        return -1;
    }
}

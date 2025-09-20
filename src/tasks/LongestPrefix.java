package tasks;

import java.util.Arrays;
import java.util.Scanner;

public class LongestPrefix {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true){
            String[] strs = {sc.nextLine(), sc.nextLine(), sc.nextLine()};
            String r = longestCommonPrefix(strs);
            System.out.println(r);
        }
    }

    public static String longestCommonPrefix(String[] strs) {
        StringBuilder ans = new StringBuilder();
        int index = 0;
        while (true){
            boolean flag = false;
            for(String s : strs){
                if (s.length() == index){
                    flag = true;
                    break;
                }
            }
            if (flag){
                break;
            }
            boolean flag2 = true;
            for(int i = 0; i < strs.length - 1 ; i++){
                if (strs[i].charAt(index) != strs[i+1].charAt(index)){
                    flag2 = false;
                    break;
                }
            }
            if (flag2){
                ans.append(strs[0].charAt(index));
            }else{
                break;
            }
            index++;
        }
        return ans.toString();
    }



}

package tasks;

import java.util.*;

public class SubLength {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            int r = lengthOfLongestSubstring(sc.nextLine());
            System.out.println(r);
        }
    }

    public static int lengthOfLongestSubstring(String s) {
        int maxValue = 0;
        int size = s.length();
        int index = 0;
        for (int i = 0; i < size; i++) {
            char symbol = s.charAt(i);
            if (s.indexOf(symbol, index) < i) {
                if (maxValue < i - index) {
                    maxValue = i - index;
                }
                index = s.indexOf(symbol, index) + 1;
            }
        }
        if (maxValue < size - index) {
            maxValue = size - index;
        }
        return maxValue;
    }

//    public static int lengthOfLongestSubstring(String s) {
//        List<Character> list = new ArrayList<>();
//        int maxValue = 0;
//        for (int i = 0; i < s.length(); i++) {
//            char symbol = s.charAt(i);
//            if(list.contains(symbol)) {
//                if (maxValue < list.size()){
//                    maxValue = list.size();
//                }
//                int lastIndex = list.indexOf(symbol);
//                list = list.subList(lastIndex + 1, list.size());
//            }
//            list.add(symbol);
//        }
//        if (maxValue < list.size()){
//            maxValue = list.size();
//        }
//
//        return maxValue;
//    }

//    public static int lengthOfLongestSubstring(String s) {
//        int size = s.length();
//        Set<Character> uniqueChars = new HashSet<>();
//        int maxLength = 0;
//        for (int i = 0; i < size; i++) {
//            uniqueChars.clear();
//            for (int j = i; j < size; j++) {
//                if (uniqueChars.contains(s.charAt(j))) {
//                    if (uniqueChars.size() > maxLength) {
//                        maxLength = uniqueChars.size();
//                    }
//                    uniqueChars.clear();
//                }
//                uniqueChars.add(s.charAt(j));
//            }
//            if (uniqueChars.size() > maxLength) {
//                maxLength = uniqueChars.size();
//            }
//        }
//        return maxLength;
//    }
}

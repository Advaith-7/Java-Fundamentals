//code to determine the unique character
import java.util.*;

class Main {
    public static void main(String[] args){
        String s = "racecar";
        Set<Character> set1 = new HashSet<>();
        for(Character x : s.toCharArray()){
            set1.add(x);
        }
        System.out.println(set1.size());
        System.out.println(set1);
    }
}
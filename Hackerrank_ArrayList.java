//ArrayList
import java.io.*;
import java.util.*;
import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        List<List<Integer>> nums  = new ArrayList<>();
        Scanner s =new Scanner(System.in);
        Integer lines = s.nextInt();
        for(int i=0;i<lines;i++){
            Integer elem=s.nextInt();
            List<Integer> temp=new ArrayList<>();
            for(int j=0;j<elem;j++){
                temp.add(s.nextInt());
            }
            nums.add(temp);
        }
        Integer queries = s.nextInt();
        for( int i = 0; i < queries; i++){
            Integer x = s.nextInt(), y = s.nextInt();
            if(x-1 < lines && y-1 < nums.get(x-1).size()){
                System.out.println(nums.get(x-1).get(y-1));
            }
            else{ 
                System.out.println("ERROR!");
            }
        }
    }
}


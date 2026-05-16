//ArrayList problem
import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main (String[] args){
        List<Integer> a = new ArrayList<>();
         a.add(0);
         a.add(0);
         a.add(1);
         a.add(1);
         a.add(2);
         System.out.println("Before:\t"+a);
         
         for(int i=0;i<a.size()-1;){
             if(a.get(i).equals(a.get(i+1)))
             a.remove(i+1);
             else i++;
         }
         System.out.println("\nAfter:\t"+a);
         
        int b = a.size(); 
        System.out.println("The Total Number of elements in the Array:\t" + b);
             
         }
    }
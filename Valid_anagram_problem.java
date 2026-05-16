
//Valid anagram problem
class Solution {
        public static Map<Character, Integer> counter(String a){
        Map<Character , Integer> hm = new HashMap<>();
        for(Character x: a.toCharArray()){
            if(hm.containsKey(x))        
                hm.put(x, hm.get(x)+1);
            else 
                hm.put(x,1);
        }
        return(hm);
    }
     public boolean isAnagram(String s, String t) {
        return(counter(s).equals(counter(t)));
     }
    
}
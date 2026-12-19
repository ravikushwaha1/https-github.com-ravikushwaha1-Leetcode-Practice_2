class Solution {
    public int firstUniqChar(String s) {
        HashMap<Character , Integer> ravi = new HashMap<>();
        for(int i = 0; i < s.length();i++){
            char ch = s.charAt(i);
            ravi.put(ch , ravi.getOrDefault(ch , 0) + 1);
        }
        for(int i = 0; i < s.length();i++){
            char ch = s.charAt(i);
            if(ravi.get(ch) == 1){
                return i;
            }
        }
        return -1;


    }
}
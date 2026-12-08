class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        char[] ravi = s.toCharArray();
        char[] kumar = t.toCharArray();

        Arrays.sort(ravi);
        Arrays.sort(kumar);

        return Arrays.equals(ravi , kumar);
       
    }
}
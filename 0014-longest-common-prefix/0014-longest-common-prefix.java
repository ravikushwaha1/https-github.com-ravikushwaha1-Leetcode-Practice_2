class Solution {
    public String longestCommonPrefix(String[] strs) {
        int n = strs.length - 1;

        Arrays.sort(strs);
        StringBuilder ravi = new StringBuilder();
        char[] first = strs[0].toCharArray();
        char[] last = strs[n].toCharArray();

        for(int i = 0; i < first.length && i < last.length;i++){
            if(first[i] != last[i]){
                break;
            }
            ravi.append(first[i]);
        }
        return ravi.toString();
    }
}
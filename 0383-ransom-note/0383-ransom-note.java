class Solution {
    public boolean canConstruct(String ran, String mag) {
        HashMap<Character, Integer> ravi = new HashMap<>();
        for (int i = 0; i < mag.length(); i++) {
            char ch = mag.charAt(i);
            ravi.put(ch, ravi.getOrDefault(ch, 0 )+ 1);
        }

        for (int i = 0; i < ran.length(); i++) {
            char ch = ran.charAt(i);
            if (!ravi.containsKey(ch) || ravi.get(ch) == 0) {
                return false;
            }

            ravi.put(ch, ravi.get(ch) - 1);
        }
        return true;
    }
}
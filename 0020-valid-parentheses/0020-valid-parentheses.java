class Solution {
    public boolean isValid(String s) {
        Stack<Character> ravi = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                ravi.push(ch);
            } else {

                if (ravi.isEmpty()) {
                    return false;
                }

                if (ch == ')' && ravi.peek() == '(') {
                    ravi.pop();

                } else if (ch == '}' && ravi.peek() == '{') {
                    ravi.pop();
                } else if (ch == ']' && ravi.peek() == '[') {
                    ravi.pop();
                } else {
                    return false;
                }

            }
        }
        return ravi.isEmpty();

    }
}
class Level0_ValidParentheses {
    public boolean isValid(String s) {
        Deque<Character> openingBracket = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '{' || ch == '[' || ch == '(') openingBracket.push(ch);
            
            else {
                if (openingBracket.isEmpty()) return false;

                if ((ch == '}' && openingBracket.peek() == '{') ||
                    (ch == ']' && openingBracket.peek() == '[') ||
                    (ch == ')' && openingBracket.peek() == '(')) {
                    openingBracket.pop();
                }
                else return false;
            }
        }
        return openingBracket.isEmpty();
    }
}

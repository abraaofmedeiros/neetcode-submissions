class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        Map<Character, Character> charMap = new HashMap<>();

        charMap.put(')', '(');
        charMap.put(']', '[');
        charMap.put('}', '{');

        for(char c : s.toCharArray()) {
            if(charMap.containsKey(c)) {
                if(!stack.isEmpty() && stack.peek() == charMap.get(c)) {
                    stack.pop();
                } else {
                    return false;
                }
            } else {
                stack.push(c);
            }
        }

        return stack.isEmpty();
    }
}

class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> stack = new ArrayDeque<>();
        int sum = 0;

        for(String operation : operations) {
            switch(operation) {
                case "+": {
                    int top = stack.pop();
                    int newTop = top + stack.peek();
                    
                    stack.push(top);
                    stack.push(newTop);

                    sum += newTop;
                    break;
                }
                case "D": {
                    int newTop = stack.peek() * 2;
                    
                    stack.push(newTop);

                    sum += newTop;
                    break;
                }
                case "C":
                    sum -= stack.pop();
                    break;
                default: {
                    int newTop = Integer.parseInt(operation);
                    stack.push(newTop);

                    sum += newTop;
                    break;
                }
            }
        }
        return sum;
    }
}
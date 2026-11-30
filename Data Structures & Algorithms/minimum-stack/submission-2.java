class MinStack {
    private Deque<Integer> stack;

    public MinStack() {
        this.stack = new ArrayDeque<>();
    }
    
    public void push(int val) {
        this.stack.push(val);
    }
    
    public void pop() {
        this.stack.pop();
    }
    
    public int top() {
        return this.stack.peek();
    }
    
    public int getMin() {
        LinkedList<Integer> values = new LinkedList<>();
        int min = this.stack.peek();

        while(!this.stack.isEmpty()) {
            if(this.stack.peek() < min) {
                min = this.stack.peek();
            }

            values.add(0, this.stack.pop());
        }

        for(int value : values) {
            this.stack.push(value);
        }

        return min;
    }
}

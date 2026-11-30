class MinStack {
    private Deque<Long> stack;
    private long min;

    public MinStack() {
        this.stack = new ArrayDeque<>();
    }
    
    public void push(int val) {
        if(this.stack.isEmpty()) {
            this.min = val;
        }
        
        this.stack.push((long) val - min);
        this.min = Math.min((long) val, min);
    }
    
    public void pop() {
        long popped = this.stack.pop();

        if(popped < 0) {
            this.min -= popped;
        }
    }
    
    public int top() {
        if(this.stack.peek() > 0) {
            return (int) (this.stack.peek() + this.min);
        } else {
            return (int) this.min;
        }
    }
    
    public int getMin() {
        return (int) this.min;
    }
}

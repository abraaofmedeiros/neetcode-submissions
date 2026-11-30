class NodeList {
    public int val;
    public NodeList previous;
    public NodeList next;

    public NodeList(int val, NodeList previous, NodeList next) {
        this.previous = previous;
        this.val = val;
        this.next = next;
    }

    public NodeList(int val) {
        this(val, null, null);
    }

    public NodeList() {
        this(0, null, null);
    }
}

class Deque {
    private NodeList left;
    private NodeList right;

    public Deque() {
        this.left = new NodeList();
        this.right = new NodeList();

        this.left.next = right;
        this.right.previous = left;
    }

    public boolean isEmpty() {
        return this.left.next == this.right;
    }

    public void append(int value) {
        NodeList previous = this.right.previous;
        NodeList next = this.right;

        NodeList node = new NodeList(value, previous, next);

        previous.next = node;
        next.previous = node;
    }

    public void appendleft(int value) {
        NodeList previous = this.left;
        NodeList next = this.left.next;

        NodeList node = new NodeList(value, previous, next);

        previous.next = node;
        next.previous = node;
    }

    public int pop() {
        if(this.isEmpty()) {
            return -1;
        }

        NodeList popped = this.right.previous;
        NodeList newTail = popped.previous;

        newTail.next = this.right;
        this.right.previous = newTail;

        return popped.val;
    }

    public int popleft() {
        if(this.isEmpty()) {
            return -1;
        }

        NodeList popped = this.left.next;
        NodeList newHead = popped.next;

        newHead.previous = this.left;
        this.left.next = newHead;

        return popped.val;
    }
}

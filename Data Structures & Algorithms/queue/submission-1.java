class Node {
    public int val;
    public Node prev;
    public Node next;

    public Node(int val) {
        this.prev = null;
        this.next = null;
        this.val = val;
    }

    public Node() {
        this(0);
    }
}

class Deque {
    private Node left;
    private Node right;

    public Deque() {
        this.left = new Node();
        this.right = new Node();

        this.left.next = right;
        this.right.prev = left;
    }

    public boolean isEmpty() {
        return this.left.next == this.right;
    }

    public void append(int value) {
        Node node = new Node(value);

        Node prev = this.right.prev;
        Node next = this.right;

        node.next = next;
        node.prev = prev;

        prev.next = node;
        next.prev = node;
    }

    public void appendleft(int value) {
        Node node = new Node(value);

        Node prev = this.left;
        Node next = this.left.next;

        node.next = next;
        node.prev = prev;

        prev.next = node;
        next.prev = node;
    }

    public int pop() {
        if(this.isEmpty()) {
            return -1;
        }

        Node popp = this.right.prev;

        // New Tail
        Node node = popp.prev;
        Node next = this.right;

        node.next = next;
        next.prev = node;

        return popp.val;
    }

    public int popleft() {
        if(this.isEmpty()) {
            return -1;
        }

        Node popp = this.left.next;

        // New Head
        Node node = popp.next;
        Node prev = this.left;

        node.prev = prev;
        prev.next = node;

        return popp.val;
    }
}

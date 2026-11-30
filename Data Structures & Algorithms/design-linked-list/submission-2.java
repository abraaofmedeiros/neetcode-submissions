// Doubly linked
class NodeList {
    public int val;
    public NodeList next;
    public NodeList previous;

    public NodeList(int val, NodeList previous, NodeList next) {
        this.val = val;
        this.previous = previous;
        this.next = next;
    }

    public NodeList(int val) {
        this(val, null, null);
    }

    public NodeList() {
        this(0, null, null);
    }
}

class MyLinkedList {
    private NodeList head;
    private NodeList tail;
    private int length;
    
    public NodeList getHead() {
        return head;
    }

    public int getLength() {
        return length;
    }

    public MyLinkedList() {
        this.head = new NodeList();
        this.tail = new NodeList();

        this.head.next = this.tail;
        this.tail.previous = this.head;

        this.length = 0;
    }
    
    public void addAtHead(int val) {
        NodeList node = new NodeList(val, this.head, this.head.next);
        this.head.next.previous = node;
        this.head.next = node;
        this.length++;
    }

    public void addAtTail(int val) {
        NodeList node = new NodeList(val, this.tail.previous, this.tail);
        this.tail.previous.next = node;
        this.tail.previous = node;
        this.length++;
    }

    private NodeList getNodeAtIndex(int index) {
        if(index > this.length) {
            return null;
        }

        NodeList node = this.head;

        for(int i = 0; i <= index; i++) {
            node = node.next;
        }

        return node;
    }

    public void addAtIndex(int index, int val) {
        NodeList nodeAtIndex = getNodeAtIndex(index);

        if(nodeAtIndex == null) {
            return;
        }

        System.out.println("Node At index: " + nodeAtIndex.val);

        NodeList node = new NodeList(val, nodeAtIndex.previous, nodeAtIndex);
        nodeAtIndex.previous.next = node;
        nodeAtIndex.previous = node;
        
        this.length++;
    }
    
    public void deleteAtIndex(int index) {
        if(index == this.length) {
            return;
        }

        NodeList nodeAtIndex = getNodeAtIndex(index);

        if(nodeAtIndex == null) {
            return;
        }

        nodeAtIndex.next.previous = nodeAtIndex.previous;
        nodeAtIndex.previous.next = nodeAtIndex.next;

        this.length--;
    }

    public int get(int index) {
        if(index == this.length) {
            return -1;
        }

        NodeList nodeAtIndex = getNodeAtIndex(index);

        if(nodeAtIndex == null) {
            return -1;
        }

        return nodeAtIndex.val;
    }
}
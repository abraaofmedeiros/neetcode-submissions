class NodeList {
    public int val;
    public NodeList next;

    public NodeList(int val, NodeList next) {
        this.val = val;
        this.next = next;
    }

    public NodeList(int val) {
        this(val, null);
    }

    public NodeList() {
        this(0, null);
    }
}


class MyLinkedList {
    private NodeList head;
    private int length;
    
    public NodeList getHead() {
        return head;
    }

    public int getLength() {
        return length;
    }

    public MyLinkedList() {
        this.head = new NodeList();

        this.length = 0;
    }
    
    public int get(int index) {
        if(index >= this.length) {
            return -1;
        }

        NodeList node = this.head;

        for(int i = 0; i <= index; i++) {
            node = node.next;
        }

        return node.val;
    }
    
    public void addAtHead(int val) {
        NodeList node = new NodeList(val, this.head.next);
        
        this.head.next = node;
        this.length++;
    }

    public void addAtTail(int val) {
        NodeList node = new NodeList(val);
        
        NodeList previous = this.head;

        while(previous.next != null) {
            previous = previous.next;
        }

        previous.next = node;
        this.length++;
    }
    
    public void addAtIndex(int index, int val) {
        if(index > this.length) {
            return;
        }

        NodeList node = new NodeList(val);
  
        NodeList previous = this.head;

        for(int i = 0; i < index; i++) {
            previous = previous.next;
        }

        node.next = previous.next;
        previous.next = node;
        
        this.length++;
    }
    
    public void deleteAtIndex(int index) {
        if(index >= this.length) {
            return;
        }

        if(this.length == 0) {
            return;
        }

        NodeList previous = this.head;

        for(int i = 0; i < index ; i++) {
            previous = previous.next;
        }

        previous.next = previous.next.next;

        this.length--;
    }
}
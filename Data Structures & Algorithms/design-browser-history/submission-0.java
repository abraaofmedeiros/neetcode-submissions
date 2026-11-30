class ListNode {
    public String url;
    public ListNode back;
    public ListNode forward;

    public ListNode(String url, ListNode back, ListNode forward) {
        this.url = url;
        this.back = back;
        this.forward = forward;
    }

    public ListNode(String url) {
        this(url, null, null);
    }

    public ListNode() {
        this(null, null, null);
    }
}

class BrowserHistory {
    private ListNode left;
    private ListNode current;

    public BrowserHistory(String homepage) {
        this.left = new ListNode();
        this.current = new ListNode(homepage, this.left, null);
        
        this.left.forward = current;
    }
    
    public ListNode getCurrent() {
        return current;
    }

    public void visit(String url) {
        ListNode node = new ListNode(url, this.current, null);

        this.current.forward = node;
        this.current = node;
    }

    public String back(int steps) {
        int i = steps;

        ListNode current = this.current;

        while (i > 0 && current.back != this.left) {
            current = current.back;
            i--;
        }

        this.current = current;
        return this.current.url;
    }

    public String forward(int steps) {
        int i = steps;

        ListNode current = this.current;

        while (i > 0 && current.forward != null) {
            current = current.forward;
            i--;
        }

        this.current = current;
        return this.current.url;
    }
}
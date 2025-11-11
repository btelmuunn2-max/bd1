package BD1;


public class ChainNode {
    Object element;
    ChainNode next;

    public ChainNode() {}

    public ChainNode(Object element) {
        this.element = element;
    }

    public ChainNode(Object element, ChainNode next) {
        this.element = element;
        this.next = next;
    }
}

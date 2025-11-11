package BD1;

public class Chain {
    protected ChainNode firstNode;
    protected int size;

    public Chain(int initialCapacity) {
        firstNode = null;
        size = 0;
    }

    public Chain() {
        this(0);
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public Object get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        ChainNode currentNode = firstNode;
        for (int i = 0; i < index; i++) {
            currentNode = currentNode.next;
        }

        return currentNode.element;
    }

    public void add(int index, Object theElement) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        if (index == 0) {
            firstNode = new ChainNode(theElement, firstNode);
        } else {
            ChainNode p = firstNode;
            for (int i = 0; i < index - 1; i++) {
                p = p.next;
            }
            p.next = new ChainNode(theElement, p.next);
        }
        size++;
    }

    public void add(Object theElement) {
        add(size, theElement);
    }

    public Object remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        Object removedElement;
        if (index == 0) {
            removedElement = firstNode.element;
            firstNode = firstNode.next;
        } else {
            ChainNode p = firstNode;
            for (int i = 0; i < index - 1; i++) {
                p = p.next;
            }
            removedElement = p.next.element;
            p.next = p.next.next;
        }
        size--;
        return removedElement;
    }
}

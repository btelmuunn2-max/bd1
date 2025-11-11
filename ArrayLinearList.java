package BD1;

public class ArrayLinearList {
    protected Object[] element;
    protected int size;

    public ArrayLinearList(int initialCapacity) {
        if (initialCapacity < 1) {
            throw new IllegalArgumentException("Initial capacity must be >= 1");
        }
        element = new Object[initialCapacity];
        size = 0;
    }

    public ArrayLinearList() {
        this(10);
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
        return element[index];
    }

    public void add(int index, Object theElement) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        if (size == element.length) {
            Object[] newArray = new Object[2 * element.length];
            System.arraycopy(element, 0, newArray, 0, element.length);
            element = newArray;
        }

        for (int i = size - 1; i >= index; i--) {
            element[i + 1] = element[i];
        }

        element[index] = theElement;
        size++;
    }

    public void add(Object theElement) {
        add(size, theElement);
    }

    public Object remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        Object removedElement = element[index];

        for (int i = index; i < size - 1; i++) {
            element[i] = element[i + 1];
        }

        element[--size] = null;
        return removedElement;
    }
}


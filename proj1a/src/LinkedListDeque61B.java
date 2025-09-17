import java.util.ArrayList;
import java.util.List;

public class LinkedListDeque61B<T> implements Deque61B<T>{
    private int size = 0;

    private Node iterator;
    // double-linked node
    private class Node {
        public Node prev;
        public T value;
        public Node next;
        public Node() {}
        public Node(T t) {
            value = t;
        }
    }
    private Node sentinel = null;
    private Node last = null;

    @Override
    public void addFirst(T x) {
        // when you use a object, you should consider if it is null!
        Node tmp = new Node(x);
        Node ori =  sentinel.next;
        tmp.next = ori;
        if (ori != null) ori.prev = tmp;
        sentinel.next = tmp;
        tmp.prev = sentinel;
        if (size == 0) last = tmp;
        size++;
    }

    @Override
    public void addLast(T x) {
        if (size == 0) addFirst(x);
        else {
            Node newNode = new Node(x);
            last.next = newNode;
            newNode.prev = last;
            last = newNode;
            size++;
        }
    }

    @Override
    public List<T> toList() {
        List<T> returnList = new ArrayList<>();
        Node it = sentinel.next;
        while (it != null) {
            returnList.add(it.value);
            it = it.next;
        }
        return returnList;
    }

    @Override
    public boolean isEmpty() {
        return sentinel == last;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public T removeFirst() {
        if (size == 0) return null;
        Node oriFirst = sentinel.next;
        T val = oriFirst.value;
        sentinel.next = oriFirst.next;
        Node next = oriFirst.next;
        if (next != null) next.prev = sentinel;
        size--;
        return val;
    }

    @Override
    public T removeLast() {
        if (size == 0) return null;
        T val = last.value;
        last.prev.next = null;
        last.prev = null;
        size--;
        return val;
    }

    @Override
    public T get(int index) {
        if (index > size - 1) return null;
        Node it = sentinel.next;
        int cnt = 0;
        while (it != null && cnt < index) {
            it = it.next;
            cnt++;
        }
        return it.value;
    }

    @Override
    public T getRecursive(int index) {
        if (index > size - 1) return null;
        return getRecursiveHelper(sentinel.next, index);
    }

    // when parameter is not enough for recursion, use a helper method
    private T getRecursiveHelper(Node it, int index) {
        if (index == 0) return it.value;
        else {
            return getRecursiveHelper(it.next, index - 1);
        }
    }

    public LinkedListDeque61B() {
        sentinel = new Node();
        last = sentinel;
        size = 0;
    }
}

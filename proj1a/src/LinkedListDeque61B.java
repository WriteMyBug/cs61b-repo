import java.util.ArrayList;
import java.util.List;

public class LinkedListDeque61B<T> implements Deque61B<T>{
    private int size = 0;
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
        return false;
    }

    @Override
    public int size() {
        return 1;
    }

    @Override
    public T removeFirst() {
        return null;
    }

    @Override
    public T removeLast() {
        return null;
    }

    @Override
    public T get(int index) {
        return null;
    }

    @Override
    public T getRecursive(int index) {
        return null;
    }

    public LinkedListDeque61B() {
        sentinel = new Node();
        last = sentinel;
        size = 0;
    }
}

package lists;


import java.util.Objects;
import java.util.function.Predicate;

public class MyLinkedList<E> implements IMyArray<E> {

    Node<E> head;             //начальная, prev = NULL
    Node<E> tail;            //последняя, next = NULL
    int size;               //размер

    @Override
    public boolean add(E element) {
        //для первой ноды - предыдущая равно NULL
        //для последней ноды - следующая равна NULL

        //формируем ноду
        Node<E> newNode = new Node<>(element, null, null);

        //если размер равен нулю, то приравниваем (нода одна)
        if (size == 0) {
            head = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
        }

        tail = newNode;
        size++;
        return true;
    }


    @Override
    public boolean add(int index, E element) {

        if (index == size) {    //если индекс равен размеру - то есть вставка в конец, мы используем обычный add(element)
            return add(element);
        }

        Node<E> node = getNodeByIndex(index);
        Node<E> newNode = new Node<>(element, node.prev, node);

        node.prev = newNode;
        if (index != 0) {
            newNode.prev.next = newNode; //newNode.prev - это из Node<E> newNode = new Node<>(element, node.prev, node);
        } else {
            head = newNode;
            size++;
        }

        return true;
    }

    private Node<E> getNodeByIndex(int index) {

        if (index < 0 || index > size)
            throw new IndexOutOfBoundsException();

        Node<E> node;
        //ищем индекс ноды - если больше/меньше половины размера
        if (index < size / 2) {
            node = head;
            for (int i = 0; i < index; i++) {
                node = node.next;
            }
        } else {
            node = tail;
            for (int i = size - 1; i > index; i--) {
                node = node.prev;
            }
        }

        return node;
    }

    @Override
    public E get(int index) {

        return getNodeByIndex(index).data;
    }

    @Override
    public int size() {

        return size;
    }

    @Override
    public int indexOf(E obj) {

        int index = 0;

        for (Node<E> cur = head; cur != null; cur = cur.next, index ++) {

            if (Objects.equals(cur.data, obj))
                return index;
        }

        return -1;
    }

    @Override
    public int lastIndexOf(E obj) {

        int index = size-1;

        for (Node<E> cur = tail; cur != null; cur = cur.prev, index --) {

            if (Objects.equals(cur.data, obj))
                return index;
        }

        return -1;
    }

    @Override
    public E remove(int index) {

        Node<E> node = getNodeByIndex(index);

        //сохраняем удаляемый элемент, чтобы вернуть его в конце
        E removed = node.data;

        Node<E> prevNode = node.prev;
        Node<E> nextNode = node.next;

        //если удаляемая нода - первая, то голова становится следующей
        if (prevNode == null)
            head = nextNode;
        else
            prevNode.next = nextNode;

        //если удаляемая нода - последняя, то хвост становится предыдущей
        if (nextNode == null)
            tail = prevNode;
        else
            nextNode.prev = prevNode;

        //очищаем удаленную ноду
        node.prev = null;
        node.next = null;
        node.data = null;
        size--;

        return removed;
    }

    @Override
    public boolean remove(E obj) {

        int index = indexOf(obj);   //находим индекс удаляемого элемента
        if (index < 0)
            return false;

        remove(index); //удаляем по индексу, который нашли через indexOf
        return true;
    }

    @Override
    public boolean contains(E obj) {

        return indexOf(obj) >= 0;
    }

    @Override
    public Object[] toArray() {

        Object[] res = new Object[size];
        int i = 0;

        for (Node<E> cur = head; cur != null; cur = cur.next, i++) {
            res[i++] = cur.data;
        }

        return res;
    }

    public void clear() {

        Node<E> cur = head;

        while (cur != null) {
            Node<E> next = cur.next;
            cur.prev = null;
            cur.next = null;
            cur.data = null;
            cur = next;
        }

        head = null;
        tail = null;
        size = 0;

    }

    @Override
    public boolean removeIf(Predicate<E> predicate) {
        return false;
    }

    @Override
    public int indexOf(Predicate<E> predicate) {
        return 0;
    }

    @Override
    public int lastIndexOf(Predicate<E> predicate) {
        return 0;
    }


    static void main(String[] args) {
        MyLinkedList<Integer> list = new MyLinkedList<>();


        // 1) add(E)
        System.out.println("\n1) add(E)");
        list.add(10);
        list.add(20);
        list.add(30);
        printState(list, "after add 10,20,30");

        // 2) add(index, E)
        System.out.println("\n2) add(index, E)");
        list.add(0, 5);      // в начало
        printState(list, "after add(0,5) expected [5,10,20,30]");

        list.add(2, 15);     // в середину
        printState(list, "after add(2,15) expected [5,10,15,20,30]");

        list.add(list.size, 40); // в конец (через size поле)
        printState(list, "after add(size,40) expected [5,10,15,20,30,40]");

        // 3) Проверка исключений add(index)
        System.out.println("\n3) add(index) exceptions");
        tryAdd(list, -1, 999);
        tryAdd(list, list.size + 1, 999);
    }


    private static <E> void printState(MyLinkedList<E> list, String label) {
        System.out.println(label);
        System.out.println("size field = " + list.size);
        System.out.println("head = " + (list.head == null ? "null" : list.head.data));
        System.out.println("tail = " + (list.tail == null ? "null" : list.tail.data));
        System.out.print("list = [ ");

        Node<E> cur = list.head;
        while (cur != null) {
            System.out.print(cur.data + " ");
            cur = cur.next;
        }
        System.out.println("]");
    }

    private static <E> void tryAdd(MyLinkedList<E> list, int index, E value) {
        try {
            list.add(index, value);
            System.out.println("add(" + index + "," + value + ") OK (unexpected if index invalid)");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("add(" + index + "," + value + ") -> IndexOutOfBoundsException OK");
        }
    }
}
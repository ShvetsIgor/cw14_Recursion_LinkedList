package lists;

public class Node<E> {

    E data;                 //данные которые хранятся в ноде
    Node<E> prev;           // ссылка на предыдущую
    Node<E> next;           //ссылка на следующую

    //конструктор для ноды
    public Node(E data, Node<E> prev, Node<E> next) {
        this.data = data;
        this.prev = prev;
        this.next = next;
    }


}

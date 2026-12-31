package DoublyLinkedList;

public class main {
    public static void main(String[] args) {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<Integer>();

        list.addFirst(7);
        list.addFirst(8);
        list.addFirst(5);
        list.addLast(6);
        list.addLast(2);
        list.addLast(1);
        list.removeFirst();
        list.removeLast();

        System.out.println("List after adding:");
        list.display();
        System.out.println("Size: " + list.size());

        System.out.println("First element: " + list.getFirst());
        System.out.println("Last element: " + list.getLast());

        System.out.println("Removed First: " + list.removeFirst());
        System.out.println("Removed Last: " + list.removeLast());

        System.out.println("List after removing:");
        list.display();
        System.out.println("Final Size: " + list.size());
}}

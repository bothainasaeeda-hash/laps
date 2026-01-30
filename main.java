package CirculyLinkedList;

public class main {
    public static void main(String[] args) {
        circularLinkedList<String> clist=new CircularLinkedList<>();
        clist.addFirst("Gamdan");
        clist.addFirst("Ali");
        clist.addFirst("Emad");
        clist.addLast("Iss ALdain");
        clist.addLast("Abdu");
        clist.removeFirst();
        clist.removeLast();
        clist.display();




    }
}
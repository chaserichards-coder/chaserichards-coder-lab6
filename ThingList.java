import java.util.Random;

public class ThingList {

    private class Node {
        Thing data;
        Node next;
    }

    private Node head;

    public void addThing(Thing t) {
        Node n = new Node();
        n.data = t;
        n.next = head;
        head = n;
    }

    public void printAll() {
        for (Node n = head; n != null; n = n.next) {
            System.out.println(n.data);
        }
        System.out.println("done");
    }

    public void moveAll(Random rand) {
        for (Node n = head; n != null; n = n.next) {
            n.data.maybeTurn(rand);
            n.data.step();
        }
    }
}

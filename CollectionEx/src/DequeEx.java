import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.concurrent.LinkedBlockingDeque;

public class DequeEx {

    public static void main(String[] args)
            throws InterruptedException {

        ArrayDeque<String> ad = new ArrayDeque<String>();

        ad.add("Dinnesh");
        ad.addFirst("Ravi");
        ad.addLast("Arjun");

        System.out.println("ArrayDeque: " + ad);

        ad.offerFirst("Kiran");
        ad.offerLast("Rahul");

        System.out.println("After adding: " + ad);

        System.out.println("Get first: " + ad.getFirst());
        System.out.println("Get last: " + ad.getLast());

        System.out.println("Peek first: " + ad.peekFirst());
        System.out.println("Peek last: " + ad.peekLast());

        System.out.println("Remove first: " + ad.removeFirst());
        System.out.println("Remove last: " + ad.removeLast());

        System.out.println("After removing: " + ad);

        System.out.println("Poll first: " + ad.pollFirst());
        System.out.println("Poll last: " + ad.pollLast());

        System.out.println("Remaining: " + ad);

        ad.push("Dinnesh");

        System.out.println("After push: " + ad);
        System.out.println("Pop: " + ad.pop());

        System.out.println("Contains: " + ad.contains("Dinnesh"));
        System.out.println("Size: " + ad.size());


        LinkedList<String> ll = new LinkedList<String>();

        ll.offerFirst("Dinnesh");
        ll.offerLast("Ravi");
        ll.offerLast("Arjun");

        System.out.println("\nLinkedList as Deque: " + ll);

        System.out.println("First: " + ll.peekFirst());
        System.out.println("Last: " + ll.peekLast());

        ll.pollFirst();
        ll.pollLast();

        System.out.println("Remaining: " + ll);


        LinkedBlockingDeque<String> lbd =
                new LinkedBlockingDeque<String>(5);

        lbd.putFirst("Dinnesh");
        lbd.putLast("Ravi");
        lbd.putLast("Arjun");

        System.out.println("\nLinkedBlockingDeque: " + lbd);

        System.out.println("Remaining capacity: "
                + lbd.remainingCapacity());

        System.out.println("Take first: " + lbd.takeFirst());
        System.out.println("Take last: " + lbd.takeLast());

        System.out.println("Remaining: " + lbd);

        lbd.offerFirst("Kiran");
        lbd.offerLast("Rahul");

        System.out.println("After adding: " + lbd);

        System.out.println("Poll first: " + lbd.pollFirst());
        System.out.println("Poll last: " + lbd.pollLast());
    }
}

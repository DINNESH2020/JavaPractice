
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class SetEx {

    public static void main(String[] args) {

        HashSet<String> hs = new HashSet<String>();

        hs.add("Dinnesh");
        hs.add("Ravi");
        hs.add("Arjun");
        hs.add("Dinnesh");
        hs.add(null);
        hs.add(null);

        System.out.println("HashSet: " + hs);

        System.out.println("Duplicate added: " + hs.add("Dinnesh"));
        System.out.println("Contains: " + hs.contains("Ravi"));
        System.out.println("Size: " + hs.size());

        hs.remove("Ravi");

        System.out.println("After removing: " + hs);

        HashSet<String> hs2 = new HashSet<String>();

        hs2.add("Dinnesh");
        hs2.add("Kiran");

        hs.addAll(hs2);

        System.out.println("After addAll: " + hs);

        hs.retainAll(hs2);

        System.out.println("After retainAll: " + hs);

        hs.clear();

        System.out.println("Empty: " + hs.isEmpty());


        LinkedHashSet<String> lhs = new LinkedHashSet<String>();

        lhs.add("Dinnesh");
        lhs.add("Ravi");
        lhs.add("Arjun");
        lhs.add("Dinnesh");
        lhs.add(null);

        System.out.println("\nLinkedHashSet: " + lhs);

        lhs.remove("Ravi");

        System.out.println("After removing: " + lhs);

        System.out.println("Contains: " + lhs.contains("Dinnesh"));
        System.out.println("Size: " + lhs.size());


        TreeSet<Integer> ts = new TreeSet<Integer>();

        ts.add(105);
        ts.add(101);
        ts.add(103);
        ts.add(102);
        ts.add(104);
        ts.add(101);

        System.out.println("\nTreeSet: " + ts);

        System.out.println("First: " + ts.first());
        System.out.println("Last: " + ts.last());

        System.out.println("Higher: " + ts.higher(103));
        System.out.println("Lower: " + ts.lower(103));

        System.out.println("Ceiling: " + ts.ceiling(103));
        System.out.println("Floor: " + ts.floor(103));

        System.out.println("HeadSet: " + ts.headSet(103));
        System.out.println("TailSet: " + ts.tailSet(103));
        System.out.println("SubSet: " + ts.subSet(102, 105));

        System.out.println("Descending: " + ts.descendingSet());

        System.out.println("Removed first: " + ts.pollFirst());
        System.out.println("Removed last: " + ts.pollLast());

        System.out.println("Final TreeSet: " + ts);
    }
}

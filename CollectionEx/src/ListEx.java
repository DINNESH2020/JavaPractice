
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;
import java.util.Stack;

public class ListEx {

    public static void main(String[] args) {

        ArrayList<String> al = new ArrayList<String>();

        al.add("Dinnesh");
        al.add("Ravi");
        al.add("Arjun");
        al.add("Dinnesh");
        al.add(null);

        System.out.println("ArrayList: " + al);

        al.add(1, "Kiran");
        System.out.println("After adding: " + al);

        System.out.println("Get: " + al.get(0));

        al.set(1, "Rahul");
        System.out.println("After updating: " + al);

        al.remove("Ravi");
        al.remove(0);

        System.out.println("After removing: " + al);
        System.out.println("Contains: " + al.contains("Dinnesh"));
        System.out.println("Index: " + al.indexOf("Dinnesh"));
        System.out.println("Last index: " + al.lastIndexOf("Dinnesh"));
        System.out.println("Size: " + al.size());
        System.out.println("Empty: " + al.isEmpty());

        ArrayList<String> al2 = new ArrayList<String>(al);

        al2.add("Vijay");

        al.addAll(al2);
        System.out.println("After addAll: " + al);

        System.out.println("Contains all: " + al.containsAll(al2));

        al.removeAll(al2);
        System.out.println("After removeAll: " + al);

        al.clear();
        System.out.println("After clearing: " + al);


        LinkedList<String> ll = new LinkedList<String>();

        ll.add("Dinnesh");
        ll.add("Ravi");
        ll.add("Arjun");

        System.out.println("\nLinkedList: " + ll);

        ll.addFirst("Kiran");
        ll.addLast("Rahul");

        System.out.println("After adding: " + ll);

        System.out.println("First: " + ll.getFirst());
        System.out.println("Last: " + ll.getLast());
        System.out.println("Get: " + ll.get(1));

        ll.set(1, "Dinnesh Mamidi");

        System.out.println("After updating: " + ll);

        ll.removeFirst();
        ll.removeLast();

        System.out.println("After removing: " + ll);

        System.out.println("Contains: " + ll.contains("Ravi"));
        System.out.println("Size: " + ll.size());


        Vector<String> v = new Vector<String>();

        v.add("Dinnesh");
        v.addElement("Ravi");
        v.addElement("Arjun");

        System.out.println("\nVector: " + v);

        v.insertElementAt("Kiran", 1);

        System.out.println("After inserting: " + v);

        System.out.println("First: " + v.firstElement());
        System.out.println("Last: " + v.lastElement());
        System.out.println("Element: " + v.elementAt(1));

        v.setElementAt("Rahul", 1);

        System.out.println("After updating: " + v);

        v.removeElement("Ravi");
        v.removeElementAt(0);

        System.out.println("After removing: " + v);
        System.out.println("Size: " + v.size());
        System.out.println("Capacity: " + v.capacity());

        v.removeAllElements();

        System.out.println("After clearing: " + v);


        Stack<String> s = new Stack<String>();

        s.push("Dinnesh");
        s.push("Ravi");
        s.push("Arjun");

        System.out.println("\nStack: " + s);

        System.out.println("Top element: " + s.peek());
        System.out.println("Position: " + s.search("Dinnesh"));
        System.out.println("Removed: " + s.pop());

        System.out.println("After pop: " + s);
        System.out.println("Empty: " + s.empty());
    }
}

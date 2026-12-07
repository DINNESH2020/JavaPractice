
import java.util.PriorityQueue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.DelayQueue;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;

public class QueueEx {

    public static void main(String[] args)
            throws InterruptedException {

        PriorityQueue<Integer> pq = new PriorityQueue<Integer>();

        pq.add(105);
        pq.offer(101);
        pq.offer(103);
        pq.offer(102);
        pq.offer(101);

        System.out.println("PriorityQueue: " + pq);

        System.out.println("Peek: " + pq.peek());
        System.out.println("Element: " + pq.element());
        System.out.println("Poll: " + pq.poll());
        System.out.println("Remove: " + pq.remove());
        System.out.println("Contains: " + pq.contains(103));
        System.out.println("Size: " + pq.size());

        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }


        ArrayBlockingQueue<String> abq =
                new ArrayBlockingQueue<String>(3);

        abq.add("Dinnesh");
        abq.put("Ravi");
        abq.offer("Arjun");

        System.out.println("\nArrayBlockingQueue: " + abq);

        System.out.println("Remaining capacity: "
                + abq.remainingCapacity());

        System.out.println("Adding Kiran: " + abq.offer("Kiran"));

        System.out.println("Peek: " + abq.peek());
        System.out.println("Take: " + abq.take());

        abq.put("Kiran");

        System.out.println("After adding: " + abq);


        LinkedBlockingQueue<String> lbq =
                new LinkedBlockingQueue<String>();

        lbq.add("Dinnesh");
        lbq.put("Ravi");
        lbq.offer("Arjun");

        System.out.println("\nLinkedBlockingQueue: " + lbq);

        System.out.println("Take: " + lbq.take());
        System.out.println("Poll: " + lbq.poll());
        System.out.println("Peek: " + lbq.peek());


        PriorityBlockingQueue<Integer> pbq =
                new PriorityBlockingQueue<Integer>();

        pbq.add(105);
        pbq.put(101);
        pbq.offer(103);

        System.out.println("\nPriorityBlockingQueue: " + pbq);

        System.out.println("Peek: " + pbq.peek());
        System.out.println("Take: " + pbq.take());
        System.out.println("Poll: " + pbq.poll());


        SynchronousQueue<String> sq =
                new SynchronousQueue<String>();

        Thread t = new Thread(new Runnable() {

            @Override
            public void run() {

                try {

                    sq.put("Dinnesh");

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();
                }
            }
        });

        t.start();

        System.out.println("\nSynchronousQueue: " + sq.take());

        t.join();

        System.out.println("Size: " + sq.size());


        DelayQueue<EmployeeTask> dq =
                new DelayQueue<EmployeeTask>();

        dq.put(new EmployeeTask("Dinnesh", 3000));
        dq.put(new EmployeeTask("Ravi", 1000));
        dq.put(new EmployeeTask("Arjun", 2000));

        System.out.println("\nDelayQueue");

        while (!dq.isEmpty()) {

            System.out.println("Completed: " + dq.take());
        }
    }
}

class EmployeeTask implements Delayed {

    private String name;
    private long time;

    public EmployeeTask(String name, long delay) {

        this.name = name;

        this.time = System.nanoTime()
                + TimeUnit.MILLISECONDS.toNanos(delay);
    }

    @Override
    public long getDelay(TimeUnit unit) {

        return unit.convert(time - System.nanoTime(),
                TimeUnit.NANOSECONDS);
    }

    @Override
    public int compareTo(Delayed d) {

        EmployeeTask task = (EmployeeTask) d;

        return Long.compare(this.time, task.time);
    }

    @Override
    public String toString() {

        return name;
    }
}

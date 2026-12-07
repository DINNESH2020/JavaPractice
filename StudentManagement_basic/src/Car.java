import java.util.Random;

public class Car extends Thread {

    private String carName;
    private static boolean winnerDeclared = false;

    public Car(String carName) {
        this.carName = carName;
    }

    @Override
    public void run() {

        Random random = new Random();

        try {

            System.out.println(carName + " started the race");

            Thread.sleep(random.nextInt(4000) + 1000);

            System.out.println(carName + " reached the pit stop");

            Thread.sleep(2000);

            System.out.println(carName + " left the pit stop");

            Thread.sleep(random.nextInt(4000) + 1000);

            finishRace();

        } catch (InterruptedException e) {
            System.out.println(carName + " was interrupted");
        }
    }

    public void finishRace() {

        synchronized (Car.class) {

            System.out.println(carName + " reached the end point");

            if (!winnerDeclared) {

                System.out.println(carName + " is the WINNER!");

                winnerDeclared = true;
            }
        }
    }
}
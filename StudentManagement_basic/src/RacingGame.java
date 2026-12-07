public class RacingGame {

    public static void main(String[] args) {

        Car car1 = new Car("Car 1");
        Car car2 = new Car("Car 2");
        Car car3 = new Car("Car 3");
        Car car4 = new Car("Car 4");
        Car car5 = new Car("Car 5");
        Car car6 = new Car("Car 6");

        System.out.println("Welcome to the Racing Game");
        System.out.println("Race Begins!");

        car1.start();
        car2.start();
        car3.start();
        car4.start();
        car5.start();
        car6.start();

        try {

            car1.join();
            car2.join();
            car3.join();
            car4.join();
            car5.join();
            car6.join();

            System.out.println("Race Completed!");

        } catch (InterruptedException e) {
            System.out.println("Race Interrupted");
        }
    }
}
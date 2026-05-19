import model.Car;

public class Main {
    static void main(String[] args) {
        Car myCar = new Car();

        myCar.accelerate();
        myCar.printStatus();
        System.out.println();
        myCar.accelerate(20);
        myCar.printStatus();
        System.out.println();
        myCar.accelerate(10, 2);
        myCar.printStatus();
    }
}

package LambdaExpression;

@FunctionalInterface
interface Vehicle {
    void start();
}

public class LambdaExample2 {

    static void main() {

        Vehicle bike = new Vehicle() {
            @Override
            public void start() {
                System.out.println("Bike Starts");

            }
        };

        bike.start();

        Vehicle car = () -> { System.out.println("Car Starts");
            System.out.println("Mercedes");

        };
        car.start();

    }
}

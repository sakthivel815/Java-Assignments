package innerClass_Collection;

public class Innerclass {
    String carName = "BMW";

    class Engine {
        String engineType = "Petrol";

        void display() {

            System.out.println("Car Name: " + carName);
            System.out.println("Engine Type: " + engineType);
        }
    }
    public static void main(String[] args) {

    	Innerclass car = new Innerclass();
    	Innerclass.Engine engine = car.new Engine();

        engine.display();
    }
}


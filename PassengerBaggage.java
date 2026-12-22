class Passenger {
    String name;
    double weight;
    String travelClass;
    Passenger(String name) {
        this.name = name;
        this.weight = 15;
        this.travelClass = "Economy";
    }
    Passenger(String name, double weight) {
        this.name = name;
        this.weight = weight;
        this.travelClass = "Economy";
    }

    Passenger(String name, double weight, String travelClass) {
        this.name = name;
        this.weight = weight;
        this.travelClass = travelClass;
    }

    void calculateFee() {
        double freeWeight, rate, fee;

        if (travelClass.equalsIgnoreCase("Economy")) {
            freeWeight = 15;
            rate = 200;
        } else {
            freeWeight = 25;
            rate = 100;
        }

        if (weight > freeWeight) {
            fee = (weight - freeWeight) * rate;
        } else {
            fee = 0;
        }

        System.out.println("Passenger Name: " + name);
        System.out.println("Baggage Weight: " + weight + " kg");
        System.out.println("Travel Class: " + travelClass);
        System.out.println("Baggage Fee: Rs." + fee);
    }
}

public class PassengerBaggage {
    public static void main(String[] args) {

        Passenger p1 = new Passenger("Arun");

        Passenger p2 = new Passenger("Priya", 20);

        Passenger p3 = new Passenger("Rahul", 30, "Business");

        p1.calculateFee();
        p2.calculateFee();
        p3.calculateFee();
    }
}
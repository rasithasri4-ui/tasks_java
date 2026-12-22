class Subscription {
    String name;
    int days;
    String planType;
    double rate;
    Subscription(String name) {
        this.name = name;
        this.days = 7;
        this.rate = 100;
        this.planType = "Basic";
    }

    Subscription(String name, int days) {
        this.name = name;
        this.days = days;
        this.rate = 90;
        this.planType = "Basic";
    }

    Subscription(String name, int days, String planType) {
        this.name = name;
        this.days = days;
        this.planType = planType;

        if (planType.equalsIgnoreCase("Basic")) {
            this.rate = 80;
        } else if (planType.equalsIgnoreCase("Premium")) {
            this.rate = 120;
        }
    }

    double calculateAmount() {
        double total = days * rate;

        if (days > 15) {
            total = total - (total * 0.10);
        }

        return total;
    }

    void display() {
        System.out.println("Customer Name: " + name);
        System.out.println("Days: " + days);
        System.out.println("Plan: " + planType);
        System.out.println("Final Amount: Rs." + calculateAmount());
        System.out.println("----------------------");
    }
}

public class FoodDelivery{
    public static void main(String[] args) {

        Subscription s1 = new Subscription("Arun");

        Subscription s2 = new Subscription("Priya", 20);

        Subscription s3 = new Subscription("Rahul", 30, "Premium");

        s1.display();
        s2.display();
        s3.display();

        // Find customer who paid highest amount
        Subscription highest = s1;

        if (s2.calculateAmount() > highest.calculateAmount()) {
            highest = s2;
        }

        if (s3.calculateAmount() > highest.calculateAmount()) {
            highest = s3;
        }

        System.out.println("Highest Paying Customer: " + highest.name);
        System.out.println("Highest Amount: Rs." + highest.calculateAmount());
    }
}
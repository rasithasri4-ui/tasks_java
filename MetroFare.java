import java.util.Scanner;

public class MetroFare {

    static double calculateFare(int age, int distance, int peak) {

        double fare = distance * 10;

        if (age < 12) {
            fare = fare - (fare * 0.50);
        }
        else if (age >= 60) {
            fare = fare - (fare * 0.30);
        }

        if (peak == 1) {
            fare = fare + (fare * 0.10);
        }

        return fare;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        double totalFare = 0;
        int discountCount = 0;

        for (int i = 0; i < n; i++) {

            int age = sc.nextInt();
            int distance = sc.nextInt();
            int peak = sc.nextInt();

            double fare = calculateFare(age, distance, peak);

            totalFare = totalFare + fare;

            if (age < 12 || age >= 60) {
                discountCount++;
            }
        }

        System.out.printf("%.2f%n", totalFare);
        System.out.println(discountCount);

        sc.close();
    }
}
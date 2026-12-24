import java.util.Scanner;

public class WaterTank {

    static int refillWater(int water, int refill) {

        water = water + refill;

        if (water > 100) {
            water = 100;
        }

        return water;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int water = sc.nextInt();
        int days = sc.nextInt();
        int consumption = sc.nextInt();
        int threshold = sc.nextInt();
        int refill = sc.nextInt();

        int count = 0;

        for (int i = 1; i <= days; i++) {

            water = water - consumption;

            if (water <= threshold) {
                water = refillWater(water, refill);
                count++;
            }
        }

        System.out.println(water);
        System.out.println(count);

        sc.close();
    }
}
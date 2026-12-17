
public class Matrix {
    public static void main(String[] args) {

        int[][] a = {{2, 3}, {1, 4}};

        int det = a[0][0] * a[1][1] - a[0][1] * a[1][0];

        if (det == 0) {
            System.out.println("Inverse not possible");
        } else {
            System.out.println("Inverse Matrix:");

            System.out.println((double)a[1][1] / det + " " +
                               (double)-a[0][1] / det);

            System.out.println((double)-a[1][0] / det + " " +
                               (double)a[0][0] / det);
        }
    }
}

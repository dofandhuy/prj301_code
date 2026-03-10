package DemoUnitTest;

public class QuadraticEquation {
     // Hàm trả về nghiệm dưới dạng mảng double[]
    public static double[] solve(double a, double b, double c) {
        if (a == 0) { 
            throw new IllegalArgumentException("Hệ số a không được bằng 0"); 
        }

        double delta = b * b - 4 * a * c;

        if (delta < 0) {
            return new double[] {}; // vô nghiệm
        } else if (delta == 0) {
            double x = -b / (2 * a);
            return new double[] { x };
        } else {
            double sqrtDelta = Math.sqrt(delta);
            double x1 = (-b + sqrtDelta) / (2 * a);
            double x2 = (-b - sqrtDelta) / (2 * a);
            return new double[] { x1, x2 };
        }
    }
}

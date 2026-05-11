import java.util.Scanner;

public class Program02_AverageOfNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of values: ");
        int n = sc.nextInt();
        double sum = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            sum += sc.nextDouble();
        }
        double avg = sum / n;
        System.out.println("Average: " + avg);
    }
}

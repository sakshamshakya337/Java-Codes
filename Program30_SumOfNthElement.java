import java.util.Scanner;

public class Program30_SumOfNthElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }
        
        System.out.print("Enter position (1-based): ");
        int pos = sc.nextInt();
        
        if (pos > 0 && pos <= n) {
            int sum = 0;
            for (int i = 0; i < pos; i++) {
                sum += arr[i];
            }
            System.out.println("Sum of first " + pos + " elements: " + sum);
        } else {
            System.out.println("Invalid position");
        }
    }
}

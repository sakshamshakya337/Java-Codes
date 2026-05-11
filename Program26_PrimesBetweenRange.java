import java.util.Scanner;

public class Program26_PrimesBetweenRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter starting number: ");
        int n = sc.nextInt();
        System.out.print("Enter ending number: ");
        int k = sc.nextInt();
        
        for (int i = n; i <= k; i++) {
            boolean isPrime = true;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime && i > 1) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}

import java.util.Scanner;

public class Program17_CheckPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        
        if (n <= 1) {
            System.out.println("Not Prime");
        } else {
            boolean isPrime = true;
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.println(n + " is Prime");
            } else {
                System.out.println(n + " is Not Prime");
            }
        }
    }
}

import java.util.Scanner;

public class Program13_TriangularSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many terms: ");
        int n = sc.nextInt();
        
        int num = 0;
        for (int i = 1; i <= n; i++) {
            num += i;
            System.out.print(num + " ");
        }
        System.out.println();
    }
}

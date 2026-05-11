import java.util.Scanner;

public class Program08_SalaryCalculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter basic salary: ");
        double basic = sc.nextDouble();
        System.out.print("Enter allowances: ");
        double allowances = sc.nextDouble();
        System.out.print("Enter deductions: ");
        double deductions = sc.nextDouble();
        System.out.print("Enter tax: ");
        double tax = sc.nextDouble();
        System.out.print("Enter bonus: ");
        double bonus = sc.nextDouble();
        
        double salary = basic + allowances - deductions - tax + bonus;
        System.out.println("Net Salary: " + salary);
    }
}

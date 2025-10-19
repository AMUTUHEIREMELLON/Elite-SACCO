
import java.util.Scanner;


/**
 *
 * @author Amutuheire
 */
import java.util.Scanner;
public class eliteSaccoii {
   public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter principal amount (UGX): ");
        double principal = scanner.nextDouble();
        System.out.print("Enter time period (years): ");
        int time = scanner.nextInt();
        double rate = 0.05; // 5% interest rate

        
        double amountWhile = principal;
        int year = 1;
        while (year <= time) {
            amountWhile = principal * (1 + rate * year);
            System.out.printf("Year %d: Amount = UGX %.2f%n", year, amountWhile);
            year++;
        }

        scanner.close();
    } 
}

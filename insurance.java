import java.util.Scanner;

public class insurance {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String buildingType = sc.nextLine();   
        double amount = sc.nextDouble();       
        int claims = sc.nextInt();               

        double premium = 0;
        double processingCharge = 0;
        double bonus = 0;

        if (buildingType.equalsIgnoreCase("Domestic")) {

            
            if (amount < 100000) {
                premium = amount * 0.003;   // 0.3%
            } else {
                premium = amount * 0.0025;  // 0.25%
            }

            processingCharge = 50;

            
            if (claims == 0) {
                bonus = (premium + processingCharge) * 0.10; // 10%
            }

        } else if (buildingType.equalsIgnoreCase("Commercial")) {

            
            if (amount < 250000) {
                premium = amount * 0.005;    // 0.5%
            } else {
                premium = amount * 0.0075;   // 0.75%
            }

            processingCharge = 80;

            
            if (claims == 0) {
                bonus = (premium + processingCharge) * 0.15; // 15%
            }
        }

        double total = premium + processingCharge - bonus;
        System.out.printf("%.2f", total);

        sc.close();
    }
}
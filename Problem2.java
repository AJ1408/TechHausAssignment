import java.util.Scanner;

class GrossPrice{
    public void price(double netPrice , double taxRate){

        if(netPrice <= 0.0) {
            throw new IllegalArgumentException("Net price must be greater than 0.");
        }
        if(taxRate < 0.0) {
            throw new IllegalArgumentException("Tax rate cannot be negative.");
        }
        else{
            double grossPrice = (netPrice )/(1 + taxRate);
            System.out.printf("Gross Price : %,.2f%n", grossPrice);
        }

    }
}



public class Problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GrossPrice price = new GrossPrice();
        System.out.print("Enter the net price: ");
        double netPrice = sc.nextDouble();
        System.out.print("Enter the tax Rate: ");
        double taxRate = sc.nextDouble();

        price.price(netPrice, taxRate);
        sc.close();
      
    }
}
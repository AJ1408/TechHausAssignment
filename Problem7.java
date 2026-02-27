import java.util.Scanner;

class OverFlowChecker {
    public void checkOverflow(int num1 , int num2){
        long sum = (long)num1 + (long)num2;
        if(sum > Integer.MAX_VALUE || sum < Integer.MIN_VALUE){
            System.out.println("Addition Overflow : Yes");
        }
        else{
                      System.out.println("Addition Overflow : No");
        }
        long multiplication = (long)num1 * (long)num2;
        if(multiplication > Integer.MAX_VALUE || multiplication < Integer.MIN_VALUE){   
             System.out.println("Multiplication Overflow : Yes");
        }
        else{
           System.out.println("Multiplication Overflow : No");
        }
    }
}
public class Problem7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st number : ");
        int num1 = sc.nextInt();
        System.out.print("Enter 2nd number : ");
        int num2 = sc.nextInt();

        OverFlowChecker checker = new OverFlowChecker();
        checker.checkOverflow(num1, num2);
        sc.close();
    }
    
}

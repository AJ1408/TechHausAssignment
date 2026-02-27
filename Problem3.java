import java.util.Scanner;
class PrimeNumber{
    public void prime(long number){
        if(number < 2){
            throw new IllegalArgumentException("Number must be greater than or equal to 2.");
        }
        boolean isPrime = true ;
        for(long i = 2; i <= Math.sqrt(number); i++){
            if(number % i == 0){
                isPrime = false;
                break;
            }
        }
        System.out.println(isPrime ? "Prime" : "Not Prime");
    }
}

public class Problem3 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter a number: ");
         long number = sc.nextInt();
        PrimeNumber num = new PrimeNumber();
        
        num.prime(number);
        sc.close();  
    }
}

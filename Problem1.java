import java.util.Scanner;

class PatternPrinter {
    
    public void printPattern(int n) {
        if (n < 1) {
            throw new IllegalArgumentException("Number must be at least 1");
        }
        
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print(n);
                if (col < row) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}

public class Problem1 {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PatternPrinter printer = new PatternPrinter();
        
            System.out.print("Enter a positive integer: ");
            int n = scanner.nextInt();
            
            // Print the pattern
            printer.printPattern(n);
            scanner.close();
       
    }
}

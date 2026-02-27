import java.util.Scanner;

class Median{
    public void findMedian(double[] arr){

        int n = arr.length;
        if(n ==0 ){
            System.out.println("Median : -1.0");
            return;
        }
        int startIdx = 0 ;
        int endIdx = n-1;
        int medianIdx = startIdx + (endIdx - startIdx)/2;
        if( n %2 ==1){
            System.out.printf("Median: %.1f%n", arr[medianIdx]);
        }
        else{
            System.out.printf("Median: %.1f%n", (arr[medianIdx] + arr[medianIdx+1])/2);
        }

    }
}
public class Problem4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Median medianFind = new Median();
        System.out.println("Enter the size of the array:");
        int n = sc.nextInt();
        double[] arr = new double[n];
        System.out.println("Enter the elements of the array:");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextDouble();
        }
        medianFind.findMedian(arr);
        sc.close();
    }
    
}

import java.util.Scanner;

class SpecialArray{
    public void checkSpecialArray(int[][] arr){
        int evenSum = 0;
        int oddSum = 0;
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                if(arr[i][j] % 2 == 0){
                    evenSum += arr[i][j];
                }
                else{
                    oddSum += arr[i][j];
                }
            }
        }
        if(evenSum == oddSum){
            System.out.println("Special Array");
        }
        else{
            System.out.println("Not a Special Array");
        }

    }
}
public class Problem5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];

        System.out.println("Enter elements for 3x3 array:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        SpecialArray checker = new SpecialArray();

        checker.checkSpecialArray(arr);
        sc.close();
    }
    
}

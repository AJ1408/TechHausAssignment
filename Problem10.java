import java.util.Scanner;

class SecondLargestFind {

    public void findSecondLargest(int[] arr) {

        if (arr == null || arr.length < 2) {
            System.out.println("Second largest element does not exist.");
            return;
        }

        int firstMax = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int num : arr) {

            if (num > firstMax) {
                secondMax = firstMax;
                firstMax = num;
            }
            else if (num > secondMax && num != firstMax) {
                secondMax = num;
            }
        }

        if (secondMax == Integer.MIN_VALUE) {
            System.out.println("Second largest element does not exist.");
        } else {
            System.out.println("Second largest element: " + secondMax);
        }
    }
}

public class Problem10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        SecondLargestFind find = new SecondLargestFind();
        find.findSecondLargest(arr);

        sc.close();
    }
}
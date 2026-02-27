import java.util.Scanner;

class VowelsChecker {

    public int countVowels(String str) {

        int count = 0;

        if (str == null || str.isEmpty()) {
            return 0;
        }

        for (int i = 0; i < str.length(); i++) {

            char ch = Character.toLowerCase(str.charAt(i));

            if (ch == 'a' || ch == 'e' || ch == 'i'
                    || ch == 'o' || ch == 'u') {
                count++;
            }
        }

        return count;
    }
}

public class Problem6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] arr = new String[n];

        System.out.println("Enter the strings:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLine();
        }

        VowelsChecker checker = new VowelsChecker();

        int maxCount = 0;
        String result = "";

        for (int i = 0; i < n; i++) {

            int count = checker.countVowels(arr[i]);

            if (count > maxCount) {
                maxCount = count;
                result = arr[i];
            }
        }

        System.out.println("String with most vowels: " + result);

        sc.close();
    }
}
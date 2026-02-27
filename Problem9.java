import java.util.Arrays;
import java.util.Comparator;

class StringSorter {
    public void sortArray(String[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        Arrays.sort(arr, Comparator.comparingInt(String::length)
                                   .thenComparing(Comparator.naturalOrder()));
    }
}

public class Problem9 {
    public static void main(String[] args) {
        String[] data = {"Banana", "Apple", "Fig", "Date", "Cherry"};
        
        StringSorter sorter = new StringSorter();
        sorter.sortArray(data);
        
        System.out.println("Sorted Array: " + Arrays.toString(data));
    }
}
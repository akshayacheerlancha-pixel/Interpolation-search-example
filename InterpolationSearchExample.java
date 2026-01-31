public class InterpolationSearchExample {

    // Interpolation Search method
    public static int interpolationSearch(int[] arr, int key) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high && key >= arr[low] && key <= arr[high]) {

            // Avoid division by zero
            if (low == high) {
                if (arr[low] == key)
                    return low;
                return -1;
            }

            // Formula for interpolation
            int pos = low + ((key - arr[low]) * (high - low)) 
                             / (arr[high] - arr[low]);

            if (arr[pos] == key)
                return pos;

            if (arr[pos] < key)
                low = pos + 1;
            else
                high = pos - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60, 70};
        int key = 40;

        int result = interpolationSearch(arr, key);

        if (result == -1)
            System.out.println("Element not found");
        el

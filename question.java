public class question {

    static int findWater(int[] arr) {

        int arr_size = arr.length;

        int left[] = new int[arr_size];
        int right[] = new int[arr_size];

        // Precompute left array
        left[0] = arr[0];
        for (int i = 1; i < arr_size; i++) {
            left[i] = Math.max(left[i - 1], arr[i]);
        }

        // Print left array
        System.out.print("LEFT  : ");
        for (int i = 0; i < arr_size; i++) {
            System.out.print(left[i] + " ");
        }
        System.out.println();

        // Precompute right array
        right[arr_size - 1] = arr[arr_size - 1];
        for (int i = arr_size - 2; i >= 0; i--) {
            right[i] = Math.max(right[i + 1], arr[i]);
        }

        // Print right array
        System.out.print("RIGHT : ");
        for (int i = 0; i < arr_size; i++) {
            System.out.print(right[i] + " ");
        }
        System.out.println();

        // Calculate trapped water
        int water = 0;
        for (int i = 0; i < arr_size; i++) {
            water += Math.min(left[i], right[i]) - arr[i];
        }

        return water;
    }

    public static void main(String[] args) {

        int arr[] = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};

        // printing original array
        System.out.print("ARRAY : ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        int ans = findWater(arr);
        System.out.println("Total trapped water = " + ans);
    }
}

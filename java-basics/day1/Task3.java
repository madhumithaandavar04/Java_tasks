import java.util.Arrays;

public class Task3 {
    /** 
     * @param arr
     * @param size
     * @return int[]
     */
    public static int[] increaseSize(int[] arr, int size) {
        int[] arr1 = new int[size];
        for (int i = 0; i < arr.length; i++) {
            arr1[i] = arr[i];
        }
        return arr1;
    }

    public static void main() {
        int[] arr1 = new int[] { 1, 2, 3, 4, 5 };

        System.out.print("Enter array size");

        // Arrays.copyOf() // method from java.util.Arrays
        arr1 = Arrays.copyOf(arr1, 10);

        // Custom method
        System.out.println("Before resizing" + " " + arr1.length);

        // arr1=increaseSize(arr1,10);
        System.out.println("After Resizing" + " " + arr1.length);

    }
}

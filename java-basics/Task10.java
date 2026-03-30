import java.util.Arrays;

public class Task10 {

    public static void main() {
        int a = 5;
        int[] arr = { 1, 2, 3, 4 };
        System.out.println("before change primitive" + a);
        changePrimitive(a);
        System.out.println(" change primitive in fn" + a);
        System.out.println("after change primitive" + a);

        System.out.println("-----------------");
        System.out.println("before change array" + Arrays.toString(arr));
        changeArray(arr);
        System.out.println(" change array inside fn" + Arrays.toString(arr));
        System.out.println("after change array" + Arrays.toString(arr));
    }

    /**
     * 
     * @param a
     */
    public static void changePrimitive(int a) {
        a = 56;
    }
/**
 * 
 * @param arr
 */
    public static void changeArray(int[] arr) {
        arr[0] = 56;
    }

}

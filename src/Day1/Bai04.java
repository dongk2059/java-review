package Day1;

public class Bai04 {
    public static void main(String[] args) {
        int[] arr = {3, -1, 9, 4};

        int max = arr[0];
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("max=" + max + ", min=" + min);   // max=9, min=-1
    }
}
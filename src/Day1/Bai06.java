package Day1;

public class Bai06 {
    public static void main(String[] args) {
        int[] chuoi = {1,2,3,4,5};
        int sum = 0;

        for(int i = 0; i<= chuoi.length;i++){
            sum += i;
        }
        System.out.println("Tổng chuỗi số là: " +sum);

    }
}

package Day1;

public class Bai10 {
    static void fibonacci(int n) {
        int a = 0;
        int b = 1;

        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int next = a + b;   // tính số kế tiếp
            a = b;              // dịch lên 1 bước
            b = next;
        }
    }

    public static void main(String[] args) {
        fibonacci(8);   // 0 1 1 2 3 5 8 13
    }
}
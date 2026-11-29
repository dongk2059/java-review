package Day1;

public class Bai01Prime {
    static boolean isPrime(int n) {
        if (n < 2) {
            return false;              // 0, 1, số âm không phải số nguyên tố
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;          // có ước khác 1 và n
            }
        }
        return true;                   // không tìm thấy ước nào
    }

    public static void main(String[] args) {
        System.out.println(isPrime(7));   // true
        System.out.println(isPrime(9));   // false
        System.out.println(isPrime(1));   // false
    }
}
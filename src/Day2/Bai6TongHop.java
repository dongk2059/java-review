package Day2;

public class Bai6TongHop {

    static int tong(int n) {
        int tong = 0;                    // ① biến cộng dồn, bắt đầu từ 0
        for (int i = 1; i <= n; i++) {   // ② dùng <= để cộng cả chính n
            tong += i;                   // ③ cộng vào tong, KHÔNG cộng vào n
        }
        return tong;                     // ④ trả về tổng
    }

    // 2. Chẵn/lẻ.          laChan(4) → true,   laChan(-3) → false
    static boolean laChan(int n) {

        if (n % 2 == 0){
            return true;
        } else {
            return false;
        }
    }

    // 3. Max của mảng.     timMax(new int[]{3, 9, 2}) → 9,   timMax(new int[]{-5, -2}) → -2
    static int timMax(int[] arr) {
        int max = arr[0];
        for (int i=0; i<arr.length; i++){
            if (arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }

    // 4. FizzBuzz 1..n: chia hết cho 3 in "Fizz", cho 5 in "Buzz", cho cả 3 và 5 in "FizzBuzz", còn lại in chính số đó
    static void fizzBuzz(int n) {
        for (int i=1; i<=n; i++){
            if (i % 3 == 0 && i % 5 == 0){
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0){
                System.out.println("Fizz");
            } else if (i % 5 == 0){
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }
        }
    }

    static int tongChan(int n) {             // ① int n: nhận MỘT SỐ, không phải mảng
        int tong = 0;
        for (int i = 1; i <= n; i++) {       // ② so với chính n, không dùng n.length
            if (laChan(i)) {                 // ③ tái dùng method laChan (viết i % 2 == 0 cũng đúng)
                tong += i;
            }
        }
        return tong;
    }

    // 5. Đếm nguyên âm (a e i o u, cả HOA lẫn thường)
//    demNguyenAm("Dat Lich Kham") → 3,   demNguyenAm("") → 0
    static int demNguyenAm(String s) {

        int dem = 0;
        for (int i=0; i<s.length(); i++){
            char c = Character.toLowerCase(s.charAt(i));
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
                dem++;
            }
        }
        return dem;
    }

    // 6. Đảo chuỗi
//    daoChuoi("java") → "avaj",   daoChuoi("") → ""
    static String daoChuoi(String s) {

        StringBuilder sb = new StringBuilder();
        for (int i=s.length()-1; i>=0; i--){
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }

    // 7. Palindrome (đọc xuôi và ngược giống nhau)
//    laPalindrome("level") → true,   laPalindrome("java") → false
    static boolean laPalindrome(String s) {

        String sLower = s.toLowerCase();
        int left = 0;
        int right = sLower.length() - 1;
        while (left < right) {
            if (sLower.charAt(left) != sLower.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(tong(0));
        System.out.println(laChan(-3));
        System.out.println(timMax(new int[]{-5, -2}));
        System.out.println(tong(5));       // 15
        System.out.println(tongChan(6));   // 12
        System.out.println(tongChan(1));   // 0

        fizzBuzz(15);
    }
}
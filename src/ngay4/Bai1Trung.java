package ngay4;

import java.util.HashSet;
import java.util.Set;

public class Bai1Trung {
    public static void main(String[] args) {
        int[] a = {3, 1, 4, 3, 2, 1, 3};

        Set<Integer> daGap = new HashSet<>();
        Set<Integer> trung = new HashSet<>();

        // TODO: for-each qua từng số x trong a
        //       nếu x KHÔNG thêm được vào daGap → thêm x vào trung
        for (int x : a) {
            if (!daGap.add(x)) {
                trung.add(x);
            }
        }

        System.out.println("Trùng: " + trung);
    }
}

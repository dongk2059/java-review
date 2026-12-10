package ngay4;

import java.util.HashMap;
import java.util.Map;

public class WordCount {
    public static void main(String[] args) {
        String cau = "kham benh Kham rang kham mat benh";

        cau = cau.toLowerCase();
        String[] tu = cau.split(" ");

        Map<String, Integer> demTu = new HashMap<>();
        for (String t : tu) {
            if (demTu.containsKey(t)) {
                demTu.put(t, demTu.getOrDefault(t,0) + 1);
            } else {
                demTu.put(t, 1);
            }   // ← (1) đóng else NGAY ĐÂY
        }       // ← (2) đóng for đếm NGAY ĐÂY

        // (3) đếm xong hết rồi mới in, một lần duy nhất
        for (Map.Entry<String, Integer> entry : demTu.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }   // đóng main
}       // đóng class
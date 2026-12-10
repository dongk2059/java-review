package ngay4;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        Map<Integer, Integer> daGap = new HashMap<>();   // giá trị → index

        for (int i = 0; i < nums.length; i++) {
            int canTim = target - nums[i];
            if (daGap.containsKey(canTim)) {
                System.out.println("[" + daGap.get(canTim) + ", " + i + "]");
                return;
            }

            daGap.put(nums[i], i);
        }
        System.out.println("Không có cặp nào");
        }}

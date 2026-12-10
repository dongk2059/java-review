package ngay3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class EqualsDemo {
    public static void main(String[] args) {
        Patient a = new Patient("An", 30, "0901234567");
        Patient b = new Patient("An", 30, "0901234567");

        System.out.println(a == b);              // dòng 1
        System.out.println(a.equals(b));         // dòng 2

        Set<Patient> set = new HashSet<>();
        set.add(a);
        set.add(b);
        System.out.println(set.size());          // dòng 3

        List<Patient> list = new ArrayList<>();
        list.add(a);
        System.out.println(list.contains(b));

        Patient x = new Patient("Lan");    // phone = null
        Patient y = new Patient("Hùng");   // phone = null
        System.out.println(x.equals(y));                  // dòng 5
        Set<Patient> set2 = new HashSet<>();
        set2.add(x);
        set2.add(y);
        System.out.println(set2.size());                  // dòng 6// dòng 4
    }
}

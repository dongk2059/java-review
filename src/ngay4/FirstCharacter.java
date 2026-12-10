package ngay4;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FirstCharacter {
    public static void main(String[] args) {


        List<String> tu = List.of("apple", "banana", "avocado", "cherry", "blueberry");
        Map<Character, List<String>> nhom = tu.stream().collect(Collectors.groupingBy(s -> s.charAt(0)));
        System.out.println(nhom);
    }
}

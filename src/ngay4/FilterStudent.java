package ngay4;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FilterStudent {
    public static void main(String[] args) {


    record SinhVien(String ten, double diem) {}

    List<SinhVien> ds = List.of(
            new SinhVien("An", 7.5),
            new SinhVien("Bình", 4.0),
            new SinhVien("Chi", 9.0),
            new SinhVien("Dũng", 6.0),
            new SinhVien("Hà", 8.5)
    );
    List<String> loc = ds.stream()
            .filter(sv -> sv.diem >= 5)
            .sorted(Comparator.comparing(SinhVien::diem).reversed())
            .limit(3)
            .map(SinhVien::ten)
            .toList();

    System.out.println("Top 3 sinh viên có điểm >= 5: " + loc);

}}

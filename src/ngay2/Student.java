package ngay2;

import java.util.Arrays;

public class Student {
    private String name;
    private double[] diem;

    public Student(String name, double[] diem) {
        setDiem(diem);
        setName(name);
    }

    public double[] getDiem() {
        return diem;
    }

    public void setDiem(double[] diem) {
        if (diem == null || diem.length == 0) {
            throw new IllegalArgumentException("Điểm không được để trống");

        }
        for (double d : diem) {
            if (d < 0 || d > 10) {
                throw new IllegalArgumentException("Điểm phải từ 0–10, nhận: " + d);
            }
        }
        this.diem = diem;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Tên không được để trống");
        }
        this.name = name;
    }

    public double diemTrungBinh() {
        double sum = 0;
        for (double d : diem) {
            sum += d;
        }
        return sum / diem.length;
    }

    public String xepLoai() {
        double dtb = diemTrungBinh();
        if (dtb >= 8) return "Giỏi";
        if (dtb >= 6.5) return "Khá";
        if (dtb >= 5) return "Trung bình";
        return "Yếu";
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", diem=" + Arrays.toString(diem) +
                ", diemTrungBinh=" + diemTrungBinh() +
                ", xepLoai='" + xepLoai() + '\'' +
                '}';
    }

    public static void main(String[] args) {
        System.out.println(new Student("An",   new double[]{8, 9, 7.5}));
        System.out.println(new Student("Bình", new double[]{6, 5.5, 7}));
        System.out.println(new Student("Chi",  new double[]{4, 3, 5}));
// new Student("Dũng", new double[]{8, 11});   ← bật lên phải ra exception
    }
}

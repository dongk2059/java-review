package ngay3;

import java.util.Objects;

public class Patient {
    // ===== Field static: dùng chung cho cả class =====
    static final int MAX_AGE = 120;   // hằng số
    static int soLuong = 0;           // đếm tổng số bệnh nhân

    // ===== Field instance: mỗi object một bản riêng =====
    private String name;
    private int age;
    private String phone;             // null = chưa có SĐT

    // ===== Constructor =====
    public Patient(String name, int age, String phone) {   // "cửa chính"
        setName(name);
        setAge(age);
        setPhone(phone);
        soLuong++;                    // đặt ở CUỐI: chỉ đếm khi tạo object thành công
    }

    public Patient(String name) {
        this(name, 0, null);          // chuyển tiếp sang cửa chính
    }

    // ===== Getter / Setter =====
    public String getName() { return name; }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Tên không được để trống");
        }
        this.name = name;
    }

    public int getAge() { return age; }

    public void setAge(int age) {
        if (age < 0 || age > MAX_AGE) {
            throw new IllegalArgumentException("Tuổi phải từ 0–" + MAX_AGE + ", nhận: " + age);
        }
        this.age = age;
    }

    public String getPhone() { return phone; }

    public void setPhone(String phone) {
        if (phone == null) {
            this.phone = null;
            return;
        }
        if (phone.length() != 10) {
            throw new IllegalArgumentException("SĐT phải đủ 10 số, nhận: " + phone);
        }
        this.phone = phone;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Patient patient = (Patient) o;
        return Objects.equals(phone, patient.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(phone);
    }

    // ===== toString: Java tự gọi khi println(object) =====
    @Override
    public String toString() {
        return String.format("Patient{name=%s, age=%d, phone=%s}",
                name, age, phone == null ? "Chưa có" : phone);
    }


    // ===== main =====
    public static void main(String[] args) {
        Patient p1 = new Patient("An", 20, "0123456789");
        Patient p3 = new Patient("Chi");
        // Patient p5 = new Patient("Em", -5, "0123456789");   // bật lên để xem lỗi

        System.out.println(p1);
        System.out.println(p3);
        System.out.println("Tổng bệnh nhân: " + Patient.soLuong);
    }
}
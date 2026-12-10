package D3;



public class Patients extends Person {
    private final int age;
    private final int MAX_AGE = 120;
    public Patients(String name, String phone, int age) {
        super(name, phone);
        if (age < 0 || age > MAX_AGE) {
            throw new IllegalArgumentException("Tuổi phải từ 0–" + MAX_AGE + ", nhận: " + age);
        }
        this.age = age;
    }

    @Override
    public String getRole() {
        return "Bệnh Nhân";
    }
}

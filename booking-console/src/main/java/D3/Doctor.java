package D3;

public class Doctor extends Person {
    private final String chuyenKhoa;

    public Doctor(String name, String phone, String chuyenKhoa) {
        super(name, phone);
        if (chuyenKhoa == null || chuyenKhoa.isBlank()) {
            throw new IllegalArgumentException("Chuyên khoa không được để trống");
        }
        this.chuyenKhoa = chuyenKhoa;
    }

    @Override
    public String getRole() {
        return "Bác  sĩ";
    }
}

package ngay2;

public class BankAccount {

    private String chuTK;
    private double soDu;
    static int soLuongTK = 0;

    public BankAccount(String chuTK, double soDu) {
        setChuTK(chuTK);

        if (soDu < 0) {
            throw new IllegalArgumentException("Số dư không được âm");
        }
        this.soDu = soDu;
        soLuongTK++;

    }

    public void chuyenKhoan(BankAccount taiKhoanNhan, double soTien) {
        if (taiKhoanNhan == null) throw new IllegalArgumentException("Tài khoản nhận không được để trống");
        if (soTien <= 0) throw new IllegalArgumentException("Số tiền chuyển phải > 0");
        if (soTien > soDu) throw new IllegalArgumentException("Số dư không đủ để chuyển");
        if (taiKhoanNhan == this) throw new IllegalArgumentException("Không thể chuyển cho chính mình");
        this.rutTien(soTien);
        taiKhoanNhan.napTien(soTien);
    }

    public String getChuTK() {
        return chuTK;
    }

    public void setChuTK(String chuTK) {
        if (chuTK == null || chuTK.isBlank()) throw new IllegalArgumentException("Chủ tài khoản không được để trống");
        this.chuTK = chuTK;
    }

    public Double getSoDu() {
        return soDu;
    }

//    public void setSoDu(Double soDu) {
//        if (soDu < 0) throw new IllegalArgumentException("Số dư phải >= 0");
//        this.soDu = soDu;
//    }

    public void napTien(double soTien) {
        if (soTien <= 0) throw new IllegalArgumentException("Số tiền nạp phải > 0");
        soDu += soTien;
    }

    public void rutTien(double soTien) {
        if (soTien <= 0) throw new IllegalArgumentException("Số tiền rút phải > 0");
        if (soTien > soDu) throw new IllegalArgumentException("Số dư không đủ để rút");
        soDu -= soTien;
    }

    @Override
    public String toString() {
        return String.format("BankAccount{chuTK=%s, soDu=%.2f}", chuTK, soDu);
    }

    public static void main(String[] args) {
        BankAccount a = new BankAccount("An", 1000.0);
        BankAccount b = new BankAccount("Bình", 500.0);
        a.napTien(500.0);          // a: 1500
        a.rutTien(200.0);          // a: 1300
        a.chuyenKhoan(b, 300.0);    // a: 1000, b: 800
        System.out.println(a);
        System.out.println(b);
        System.out.println("Tổng tài khoản: " + BankAccount.soLuongTK);
// a.rutTien(5000);      ← bật lên: "Số dư không đủ"
// a.chuyenTien(a, 100); ← bật lên: không được chuyển cho chính mình
    }
}

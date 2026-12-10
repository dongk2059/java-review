package ngay3.Employee;


import java.util.ArrayList;
import java.util.List;

abstract class Employee implements Payable {
    private final String name;

    Employee(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Tên không được để trống");
        }
        this.name = name;
    }

    public String getName() {

        return name;
    }

    public abstract double getSalary();
    @Override
    public double paymentAmount() {
        return getSalary();
    }

    @Override
    public String toString() {
        return String.format("  %s | %s | Lương=%,.0f", getClass().getSimpleName(), name, getSalary());
    }
}

class FullTime extends Employee {
    private final double luongcung;
    private final double thuong;

    FullTime(String name, double luongcung, double thuong) {
        super(name);
        if (luongcung <= 0 || thuong < 0) {
            throw new IllegalArgumentException("Lương và thưởng phải >= 0, nhận: " + luongcung + ", " + thuong);
        }
        this.luongcung = luongcung;
        this.thuong = thuong;

    }

    @Override
    public double getSalary() {
        return luongcung + thuong;
    }


}

class PartTime extends Employee {
    private final double luonggio;
    private final int sogio;

    PartTime(String name, double luonggio, int sogio) {
        super(name);
        if (luonggio <= 0 || sogio <= 0) {
            throw new IllegalArgumentException("Lương giờ và số giờ phải >= 0, nhận: " + luonggio + ", " + sogio);
        }
        this.luonggio = luonggio;
        this.sogio = sogio;
    }

    @Override
    public double getSalary() {
        return luonggio * sogio;
    }



}

interface Payable {
    double paymentAmount();
}
class Invoice implements Payable {
    private final String tenHang;
    private final int soLuong;
    private final double donGia;

    Invoice(String tenHang, int soLuong, double donGia) {
        if (tenHang == null || tenHang.isBlank()) {
            throw new IllegalArgumentException("Tên hàng không được để trống");
        }
        if (soLuong <= 0 || donGia <= 0) {
            throw new IllegalArgumentException("Số lượng và đơn giá phải > 0, nhận: " + soLuong + ", " + donGia);
        }
        this.tenHang = tenHang;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    @Override
    public double paymentAmount() {
        return soLuong * donGia;
    }

    @Override
    public String toString() {
        return String.format("Invoice | %s | %d x %,.0f = %,.0f", tenHang, soLuong, donGia, paymentAmount());
    }
}



public class PayrollDemo {
    public static void main(String[] args) {
        List<Employee> list = new ArrayList<>();
        list.add(new FullTime("An", 10_000_000, 2_000_000));
        list.add(new PartTime("Bình", 50_000, 80));   // luonggio = 50.000, sogio = 80

        double tong = 0;
        for (Employee e : list) {
            System.out.println(e);      // toString() viết ở cha, in đúng tên class con
            tong += e.getSalary();      // đa hình: mỗi loại nhân viên tự tính lương
        }
        System.out.printf("Tổng quỹ lương = %,.0f đ%n", tong);
        List<Payable> payables = new ArrayList<>();
        payables.add(new FullTime("An", 10_000_000, 2_000_000));
        payables.add(new PartTime("Bình", 50_000, 80));
        payables.add(new Invoice("Găng tay y tế", 10, 120_000));

        double tongTra = 0;
// TODO: for (Payable p : payables) { in p; cộng p.paymentAmount() vào tongTra }
        for (Payable p : payables) {
            System.out.println(p);
            tongTra += p.paymentAmount();
        }
        System.out.printf("Tổng phải trả = %,.0f đ%n", tongTra);
    }

}

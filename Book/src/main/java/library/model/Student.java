package library.model;

public class Student extends Member {
    public Student(String name, String phone) {
        super(name, phone);
    }

    @Override
    public int getMaxBooks() {
        return 3;
    }

    @Override
    public int getLoanDays() {
        return 14;
    }

    @Override
    public String getRole() {
        return "Sinh viên";
    }
}

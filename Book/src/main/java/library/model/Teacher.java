package library.model;

public class Teacher extends Member {
    public Teacher(String name, String phone) {
        super(name, phone);
    }

    @Override
    public int getMaxBooks() {
        return 5;
    }

    @Override
    public int getLoanDays() {
        return 30;
    }

    @Override
    public String getRole() {
        return "Giáo viên";
    }
}

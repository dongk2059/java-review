package library.model;

public abstract class Member {
    private static int nextId = 1;
    private final int id;
    private final String name;
    private String phone;

    public Member( String name,String phone) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Tên không được để trống");
        }

        if (phone != null && !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException("Số điện thoại không hợp lệ, nhận: " + phone);
        }
        this.name = name;
        this.phone = phone;
        this.id = nextId++;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public int getId() {
        return id;
    }
    public abstract int getMaxBooks();
    public abstract int getLoanDays();

    public abstract String getRole();

    @Override
    public String toString() {
        return String.format("#%d %s (%s)", id , name, getRole() );
    }
}

package D3;

abstract class Person {
    private static int nextId = 1;
    private final int id;
    private final String name;
    private String phone;


    public Person(String name, String phone) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Tên không được để trống");
        }
        this.name = name;
        setPhone(phone);
        this.id = nextId++;

    }

    private void setPhone(String phone) {
        if (phone == null) {
            this.phone = null;
            return;
        }
        if (phone.length() != 10) {
            throw new IllegalArgumentException("SĐT phải đủ 10 số, nhận: " + phone);
        }
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public abstract String getRole();

        @Override
        public String toString() {
            return String.format("#%d | %s | %s | %s ", id, getRole(), name, phone == null ? "chưa có SĐT" : phone);
        }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return id == person.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}



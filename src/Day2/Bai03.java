package Day2;

public class Bai03 {
    public static void main(String[] args) {
        Student[] students = {
                new Student("SV01", "An",   9,   8.5, 8),
                new Student("SV02", "Bình", 7,   6.5, 7.5),
                new Student("SV03", "Chi",  5,   6,   5.5),
                new Student("SV04", "Dũng", 4,   3.5, 5),
                new Student("SV05", "Hà",   8.5, 9,   9.5),
        };

        for (Student s : students) {
            System.out.println(s);
        }

        // Tìm sinh viên có điểm TB cao nhất
        Student best = students[0];
        for (Student s : students) {
            if (s.average() > best.average()) {
                best = s;
            }
        }
        System.out.println("🏆 Điểm TB cao nhất: " + best.getName() + " (" + String.format("%.2f", best.average()) + ")");

        System.out.println("--- Test trường hợp lỗi ---");
        try {
            new Student("SV06", "Lan", 11, 5, 5);
            System.out.println("❌ Không báo lỗi!");
        } catch (IllegalArgumentException e) {
            System.out.println("✅ " + e.getMessage());
        }
    }
}

class Student {
    private final String id;
    private String name;
    private double math;
    private double physics;
    private double chemistry;

    public Student(String id, String name, double math, double physics, double chemistry) {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("Mã sinh viên không được rỗng");
        this.id = id;
        setName(name);
        setMath(math);
        setPhysics(physics);
        setChemistry(chemistry);
    }

    public double average() {
        return (math + physics + chemistry) / 3;
    }

    public String rank() {
        double avg = average();
        if (avg >= 8)   return "Giỏi";
        if (avg >= 6.5) return "Khá";
        if (avg >= 5)   return "Trung bình";
        return "Yếu";
    }

    // Kiểm tra điểm dùng chung cho cả 3 môn
    private static double checkScore(double score, String subject) {
        if (score < 0 || score > 10)
            throw new IllegalArgumentException("Điểm " + subject + " phải trong 0–10, nhận: " + score);
        return score;
    }

    public void setMath(double math)           { this.math = checkScore(math, "Toán"); }
    public void setPhysics(double physics)     { this.physics = checkScore(physics, "Lý"); }
    public void setChemistry(double chemistry) { this.chemistry = checkScore(chemistry, "Hóa"); }

    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Tên không được rỗng");
        this.name = name.trim();
    }

    public String getId()        { return id; }
    public String getName()      { return name; }
    public double getMath()      { return math; }
    public double getPhysics()   { return physics; }
    public double getChemistry() { return chemistry; }

    @Override
    public String toString() {
        return String.format("%s | %-5s | Toán %.1f  Lý %.1f  Hóa %.1f | TB %.2f | %s",
                id, name, math, physics, chemistry, average(), rank());
    }
}
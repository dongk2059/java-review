package D3;





import java.time.LocalDate;
import java.time.LocalTime;



public class Appointment {
    private static int nextId = 1;

    private final int id;
    private final Patients patient;
    private final Doctor doctor;
    private LocalDate date;
    private LocalTime time;
    private String reason;
    private Status status;

    public Appointment(Patients patient, Doctor doctor, LocalDate date, LocalTime time, String reason) {
        if (doctor == null) {
            throw new IllegalArgumentException("Bác sĩ không được để trống");
        }
        this.doctor = doctor;
        if (patient == null) {
            throw new IllegalArgumentException("Bệnh nhân không được null");
        }
        this.patient = patient;

        setDate(date);
        setTime(time);
        setReason(reason);
        this.status = Status.PENDING;
        this.id = nextId++;                       // cấp id cuối cùng
    }

    public void setDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Ngày khám không được null");
        }
        if (date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Ngày khám không được ở quá khứ, nhận: " + date);
        }
        this.date = date;
    }

    public void setTime(LocalTime time) {
        if (time == null) {
            throw new IllegalArgumentException("Giờ khám không được null");
        }
        this.time = time;
    }

    public void setReason(String reason) {
        if (reason == null || reason.isBlank()) {
            throw new IllegalArgumentException("Lý do khám không được để trống");
        }
        this.reason = reason;
    }

    public void approve() {
        if (status != Status.PENDING) {
            throw new IllegalStateException("Chỉ duyệt lịch đang chờ, hiện tại: " + status.getLabel());
        }
        status = Status.APPROVED;
    }

    public void reject() {
        if (status != Status.PENDING) {
            throw new IllegalStateException("Chỉ từ chối lịch đang chờ, hiện tại: " + status.getLabel());
        }
        status = Status.REJECTED;
    }

    public int getId() {
        return id;
    }

    public Patients getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public Status getStatus() {
        return status;
    }

    public LocalTime getTime() {
        return time;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return String.format("#%d | %s → BS %s | %s %s | %s | %s",
                id, patient.getName(), doctor.getName(), date, time, reason, status.getLabel());
    }
    // Dùng khi ĐỌC TỪ DATABASE: id và status lấy từ DB.
// Không kiểm tra "ngày quá khứ" vì lịch cũ trong DB có thể đã qua ngày.
    public Appointment(int id, Patients patient, Doctor doctor,
                       LocalDate date, LocalTime time, String reason, Status status) {
        this.id = id;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
        this.time = time;
        this.reason = reason;
        this.status = status;
    }
    public String getReason() { return reason; }
}

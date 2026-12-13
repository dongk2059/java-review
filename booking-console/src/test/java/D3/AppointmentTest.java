package D3;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.LocalTime;
import static org.junit.jupiter.api.Assertions.*;

class AppointmentTest {

    // Hàm phụ: tạo nhanh 1 lịch hợp lệ (ngày mai, 9h)
    private Appointment taoLich() {
        return new Appointment(
                new Patients("Lan", null, 30),
                new Doctor("Minh", "0901234567", "Nội khoa"),
                LocalDate.now().plusDays(1),
                LocalTime.of(9, 0),
                "Khám tổng quát");
    }

    // ✅ MẪU: lịch mới tạo phải ở trạng thái PENDING
    @Test
    void lichMoiTao_laPending() {
        Appointment a = taoLich();                    // Arrange + Act
        assertEquals(Status.PENDING, a.getStatus());  // Assert
    }
    @Test

    void approve_thanhCong() {
        Appointment a = taoLich();
        a.approve();
        assertEquals(Status.APPROVED, a.getStatus());
    }
    @Test

    void approveRoiReject_phainemIllegalStateException() {
        Appointment a = taoLich();
        a.approve();
        assertThrows(IllegalStateException.class, () -> a.reject());
    }
    @Test

    void taoLichHomQua_phainemIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Appointment(
                new Patients("Lan", null, 30),
                new Doctor("Minh", "0901234567", "Nội khoa"),
                LocalDate.now().minusDays(1),
                LocalTime.of(9, 0),
                "Khám tổng quát"));
    }
}

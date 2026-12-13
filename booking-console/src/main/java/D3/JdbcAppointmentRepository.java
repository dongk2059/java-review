package D3;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class JdbcAppointmentRepository implements AppointmentRepository {

    // Biến 1 dòng của ResultSet thành 1 object Appointment
    private Appointment mapRow(ResultSet rs) throws SQLException {
        return new Appointment(
                rs.getInt("id"),
                new Patients(rs.getString("patient_name"), null, 0),
                new Doctor(rs.getString("doctor_name"), null, "Nội khoa"),
                rs.getObject("date", LocalDate.class),
                rs.getObject("time", LocalTime.class),
                rs.getString("reason"),
                Status.valueOf(rs.getString("status")));   // "PENDING" → Status.PENDING
    }

    // ✅ MẪU
    @Override
    public List<Appointment> findAll() {
        String sql = "SELECT * FROM appointments ORDER BY date, time";
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Appointment> ds = new ArrayList<>();
            while (rs.next()) {
                ds.add(mapRow(rs));
            }
            return ds;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi DB khi findAll", e);
        }
    }

    @Override
    public Appointment findById(int id) {
        // TODO A: SELECT … WHERE id = ?  → ps.setInt(1, id)
        //   if (rs.next()) return mapRow(rs);  không có → throw new AppointmentNotFoundException(id)
        //   ⚠️ phải setInt TRƯỚC khi executeQuery → ResultSet mở trong 1 try(...) lồng bên trong
        String sql = "SELECT * FROM appointments WHERE id = ?";
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                } else {
                    throw new AppointmentNotFoundException(id);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi DB khi findById", e);
        }

    }


    @Override
    public void deleteById(int id) {
        // TODO B: DELETE … WHERE id = ?  → int soDong = ps.executeUpdate();
        //   soDong == 0 → throw new AppointmentNotFoundException(id)
        String sql = "DELETE FROM appointments WHERE id = ?";
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int soDong = ps.executeUpdate();
            if (soDong == 0) {
                throw new AppointmentNotFoundException(id);
            }else {
                System.out.println("Đã xóa cuộc hẹn có id = " + id);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi DB khi deleteById", e);

    }}

    @Override
    public void update(Appointment a) {
        // TODO C: UPDATE appointments SET status = ? WHERE id = ?
        //   ? thứ 1 = a.getStatus().name()   (enum → chữ "APPROVED")
        //   ? thứ 2 = a.getId()
        String sql = "UPDATE appointments SET status = ? WHERE id = ?";
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getStatus().name());
            ps.setInt(2, a.getId());
            int soDong = ps.executeUpdate();
            if (soDong == 0) {
                throw new AppointmentNotFoundException(a.getId());
            } else {
                System.out.println("Đã cập nhật trạng thái cuộc hẹn có id = " + a.getId() + " thành " + a.getStatus().name());
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi DB khi update", e);
    }}

    @Override
    public List<Appointment> findByPatient(Patients patient) {
        // TODO D: giống findAll + thêm WHERE patient_name = ?  → ps.setString(1, patient.getName())
        String sql = "SELECT * FROM appointments WHERE patient_name = ? ORDER BY date, time";
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, patient.getName());
            try (ResultSet rs = ps.executeQuery()) {
                List<Appointment> ds = new ArrayList<>();
                while (rs.next()) {
                    ds.add(mapRow(rs));
                }
                return ds;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi DB khi findByPatient", e);
        }

    }

    @Override
    public Appointment save(Appointment a) {
        String sql = "INSERT INTO appointments (patient_name, doctor_name, date, time, reason, status) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            // TODO E: điền 6 dấu ?
            //   1 tên bệnh nhân   2 tên bác sĩ   (setString, lấy qua getPatient().getName() …)
            //   3 ngày  4 giờ     (setObject)
            //   5 lý do  6 trạng thái  (setString, status dùng .name())
            ps.setString(1, a.getPatient().getName());
            ps.setString(2, a.getDoctor().getName());
            ps.setObject(3, a.getDate());
            ps.setObject(4, a.getTime());
            ps.setString(5, a.getReason());
            ps.setString(6, a.getStatus().name());
            int soDong = ps.executeUpdate();
            if (soDong == 0) {
                throw new RuntimeException("Lỗi DB khi save: không có dòng nào được thêm");
            }
            // Lấy id mới sinh ra từ DB → set vào a.setId()
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return findById(rs.getInt(1));      // ✅ đọc lại bản có id thật
                } else {
                    throw new RuntimeException("Lỗi DB khi save: không lấy được id mới");
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Lỗi DB khi save", e);
        }
    }}


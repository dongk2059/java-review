package D3;

import java.util.List;

public interface AppointmentRepository {
    void save(Appointment a);
    List<Appointment> findAll();
    Appointment findById(int id);                      // không thấy → null
    List<Appointment> findByPatient(Patients patient);
    void deleteById(int id);
}

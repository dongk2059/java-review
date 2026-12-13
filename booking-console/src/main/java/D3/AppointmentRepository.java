package D3;

import java.util.List;

public interface AppointmentRepository {
    Appointment save(Appointment a);
    List<Appointment> findAll();
    Appointment findById(int id);                      // không thấy → null
    List<Appointment> findByPatient(Patients patient);
    void deleteById(int id);
    void update(Appointment a);
}

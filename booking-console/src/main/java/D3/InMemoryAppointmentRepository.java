package D3;




import java.util.ArrayList;
import java.util.List;

    public class InMemoryAppointmentRepository implements AppointmentRepository {
        private final List<Appointment> data = new ArrayList<>();

        @Override
        public Appointment save(Appointment a) {
            // TODO 1: a == null → throw IllegalArgumentException; còn lại → data.add(a)
            if (a == null) {
                throw new IllegalArgumentException("Appointment không được null");
            }
            data.add(a);
            return a;
        }

        @Override
        public List<Appointment> findAll() {
            return new ArrayList<>(data);    // trả BẢN SAO — bên ngoài không sửa được data gốc
        }

        @Override
        public Appointment findById(int id) {
            for (Appointment a : data) {
                if (a.getId() == id) {
                    return a;
                }
            }
            throw new AppointmentNotFoundException(id);                 // không thấy → null
        }

        @Override
        public List<Appointment> findByPatient(Patients patient) {
            List<Appointment> result = new ArrayList<>();
            // TODO 3: for-each data; nếu a.getPatient().equals(patient) → result.add(a)
            for (Appointment a : data) {
                if (a.getPatient().equals(patient)) {
                    result.add(a);
                }
            }
            return result;
        }

        @Override
        public void deleteById(int id) {
            findById(id);                               // không có id → throw
            data.removeIf(a -> a.getId() == id);
        }

        @Override
        public void update(Appointment a) {

        }
    }


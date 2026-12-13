package D3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HashMapAppointmentRepository implements AppointmentRepository{
    private final Map<Integer, Appointment> data= new HashMap<>();

    @Override
    public Appointment save(Appointment a) {
        if (a == null) {
            throw new IllegalArgumentException("Appointment không được null");
        }
        data.put(a.getId(), a);
        return a;
    }

    @Override
    public List<Appointment> findAll() {

        return new ArrayList<>(data.values());
    }

    @Override
    public Appointment findById(int id) {
        if (!data.containsKey(id)) {
            throw new AppointmentNotFoundException(id);
        }
        return data.get(id);
    }

    @Override
    public List<Appointment> findByPatient(Patients patient) {
        return data.values().stream()
                .filter(a -> a.getPatient().equals(patient))
                .toList();
    }

    @Override
    public void deleteById(int id) {
        if (!data.containsKey(id)) {
            throw new AppointmentNotFoundException(id);        }
        data.remove(id);
    }

    @Override
    public void update(Appointment a) {
        if (a == null) {
            throw new IllegalArgumentException("Appointment không được null");
        }
        if (!data.containsKey(a.getId())) {
            throw new AppointmentNotFoundException(a.getId());
        }
        data.put(a.getId(), a);
    }
}

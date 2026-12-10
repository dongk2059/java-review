package D3;

    public class AppointmentNotFoundException extends RuntimeException {
        public AppointmentNotFoundException(int id) {

            super("Không tìm thấy lịch #" + id);
        }
    }


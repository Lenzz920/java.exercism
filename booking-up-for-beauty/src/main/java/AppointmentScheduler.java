import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

class AppointmentScheduler {

  DateTimeFormatter format =
      DateTimeFormatter.ofPattern("M/d/uuuu HH:mm:ss").withResolverStyle(ResolverStyle.STRICT);

  public LocalDateTime schedule(String appointmentDateDescription) {
    return LocalDateTime.parse(appointmentDateDescription, format);
  }

  public boolean hasPassed(LocalDateTime appointmentDate) {
    throw new UnsupportedOperationException(
        "Please implement the AppointmentScheduler.hasPassed() method");
  }

  public boolean isAfternoonAppointment(LocalDateTime appointmentDate) {
    throw new UnsupportedOperationException(
        "Please implement the AppointmentScheduler.isAfternoonAppointment() method");
  }

  public String getDescription(LocalDateTime appointmentDate) {
    throw new UnsupportedOperationException(
        "Please implement the AppointmentScheduler.getDescription() method");
  }

  public LocalDate getAnniversaryDate() {
    throw new UnsupportedOperationException(
        "Please implement the AppointmentScheduler.getAnniversaryDate() method");
  }
}

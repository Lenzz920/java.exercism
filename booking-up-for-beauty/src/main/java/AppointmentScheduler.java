import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Locale;

class AppointmentScheduler {

  private static final int START_AFTERNOON = 12;
  private static final int END_AFTERNOON = 18;
  private static final int ANNIVERSARY_DAY = 15;
  private static final Month ANNIVERSARY_MONTH = Month.SEPTEMBER;

  private static final DateTimeFormatter SCHEDULE_FORMAT = DateTimeFormatter
          .ofPattern("M/d/uuuu H:mm:ss").withResolverStyle(ResolverStyle.STRICT);

  private static final DateTimeFormatter DESCRIPTION_FORMAT = DateTimeFormatter
          .ofPattern("'You have an appointment on' EEEE, MMMM d, uuuu, 'at' h:mm a.", Locale.US);

  public LocalDateTime schedule(String appointmentDate) {
    return LocalDateTime.parse(appointmentDate, SCHEDULE_FORMAT);
  }

  public boolean hasPassed(LocalDateTime dateToCheck) {
    return LocalDateTime.now().isAfter(dateToCheck);
  }

  public boolean isAfternoonAppointment(LocalDateTime dateTime) {
    return dateTime.getHour() >= START_AFTERNOON && dateTime.getHour() < END_AFTERNOON;
  }

  public String getDescription(LocalDateTime dateTime) {
    return dateTime.format(DESCRIPTION_FORMAT);
  }

  public LocalDate getAnniversaryDate() {
    return LocalDate.of(LocalDateTime.now().getYear(), ANNIVERSARY_MONTH, ANNIVERSARY_DAY);
  }

}

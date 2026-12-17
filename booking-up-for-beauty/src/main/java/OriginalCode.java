import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Locale;

public class OriginalCode {

    private static final int ANNIVERSARY_DAY = 15;
    private static final int ANNIVERSARY_MONTH = 9;
    private static final int AFTERNOON_START = 12;
    private static final int AFTERNOON_END = 18;

    private static final DateTimeFormatter SCHEDULE_FORMAT =
            DateTimeFormatter.ofPattern("M/d/uuuu HH:mm:ss").withResolverStyle(ResolverStyle.STRICT);

    private static final DateTimeFormatter DESCRIPTION_FORMAT =
            DateTimeFormatter.ofPattern(
                    "'You have an appointment on' EEEE, MMMM d, uuuu, 'at' h:mm a.", Locale.US);

    public LocalDateTime schedule(String appointmentDateDescription) {
        return LocalDateTime.parse(appointmentDateDescription, SCHEDULE_FORMAT);
    }

    public boolean hasPassed(LocalDateTime appointmentDate) {
        return LocalDateTime.now().isAfter(appointmentDate);
    }

    public boolean isAfternoonAppointment(LocalDateTime appointmentDate) {
        int appointmentDateHour = appointmentDate.getHour();
        return (appointmentDateHour >= AFTERNOON_START && appointmentDateHour < AFTERNOON_END);
    }

    public String getDescription(LocalDateTime appointmentDate) {
        return appointmentDate.format(DESCRIPTION_FORMAT);
    }

    public LocalDate getAnniversaryDate() {
        return LocalDate.of(LocalDate.now().getYear(), ANNIVERSARY_MONTH, ANNIVERSARY_DAY);
    }

}

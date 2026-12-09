import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

class AppointmentScheduler {
    
    //Convert string "7/25/2019 13:45:00" to LocalDateTime.of(2019, 7, 25, 13, 45, 0)
    public LocalDateTime schedule(String appointmentDateDescription) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M/dd/yyyy HH:mm:ss");
        return LocalDateTime.parse(appointmentDateDescription, formatter);
    }

    //Check if appointment date has already passed
    public boolean hasPassed(LocalDateTime appointmentDate) {
        return appointmentDate.isBefore(LocalDateTime.now());        
    }

    //Check if appointment is in the afternoon
    public boolean isAfternoonAppointment(LocalDateTime appointmentDate) {
        return ((appointmentDate.getHour() >= 12) && (appointmentDate.getHour() < 18)); 
    }

    //Convert to "You have an appointment on Friday, March 29, 2019, at 3:00 PM."
    public String getDescription(LocalDateTime appointmentDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy, 'at' h:mm a.", Locale.ENGLISH);
        return "You have an appointment on " + formatter.format(appointmentDate);
        
    }

    //Return the anniversary date with current year
    public LocalDate getAnniversaryDate() {
        return LocalDate.of(LocalDate.now().getYear(), 9, 15);
    }
}
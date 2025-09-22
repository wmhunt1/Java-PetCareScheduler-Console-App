import java.io.*;
import java.util.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Date;
/**
 * Represents an appointment for a pet.
 */
class Appointment implements Serializable {
    // Unique serial version ID for serialization compatibility
    private static final long serialVersionUID = 1L;

    private String appointmentID;
    private String petID;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private String appointmentType;
    private String notes;

    /**
     * Constructs a new Appointment.
     * @param appointmentID The unique ID of the appointment.
     * @param petID The ID of the pet associated with this appointment.
     * @param appointmentDate The date of the appointment.
     * @param appointmentTime The time of the appointment.
     * @param appointmentType The type of appointment (e.g., "Check-up").
     * @param notes Any additional notes for the appointment.
     */
    public Appointment(String appointmentID, String petID, LocalDate appointmentDate, LocalTime appointmentTime, String appointmentType, String notes) {
        this.appointmentID = Objects.requireNonNull(appointmentID, "Appointment ID cannot be null");
        this.petID = Objects.requireNonNull(petID, "Pet ID cannot be null");
        this.appointmentDate = Objects.requireNonNull(appointmentDate, "Appointment date cannot be null");
        this.appointmentTime = Objects.requireNonNull(appointmentTime, "Appointment time cannot be null");
        this.appointmentType = Objects.requireNonNull(appointmentType, "Appointment type cannot be null");
        this.notes = notes;
    }

    // Getters
    /**
     * Gets the unique ID of the appointment.
     * @return The appointment ID.
     */
    public String getAppointmentID() {
        return appointmentID;
    }

    /**
     * Gets the ID of the pet associated with this appointment.
     * @return The pet ID.
     */
    public String getPetID() {
        return petID;
    }

    /**
     * Gets the date of the appointment.
     * @return The appointment date.
     */
    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    /**
     * Gets the time of the appointment.
     * @return The appointment time.
     */
    public LocalTime getAppointmentTime() {
        return appointmentTime;
    }

    /**
     * Gets the type of appointment.
     * @return The appointment type.
     */
    public String getAppointmentType() {
        return appointmentType;
    }

    /**
     * Gets any additional notes for the appointment.
     * @return The appointment notes.
     */
    public String getNotes() {
        return notes;
    }

    // Setters
    /**
     * Sets the unique ID of the appointment.
     * @param appointmentID The new appointment ID.
     */
    public void setAppointmentID(String appointmentID) {
        this.appointmentID = Objects.requireNonNull(appointmentID, "Appointment ID cannot be null");
    }

    /**
     * Sets the ID of the pet for this appointment.
     * @param petID The new pet ID.
     */
    public void setPetID(String petID) {
        this.petID = Objects.requireNonNull(petID, "Pet ID cannot be null");
    }

    /**
     * Sets the date of the appointment.
     * @param appointmentDate The new appointment date.
     */
    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = Objects.requireNonNull(appointmentDate, "Appointment date cannot be null");
    }

    /**
     * Sets the time of the appointment.
     * @param appointmentTime The new appointment time.
     */
    public void setAppointmentTime(LocalTime appointmentTime) {
        this.appointmentTime = Objects.requireNonNull(appointmentTime, "Appointment time cannot be null");
    }

    /**
     * Sets the type of appointment.
     * @param appointmentType The new appointment type.
     */
    public void setAppointmentType(String appointmentType) {
        this.appointmentType = Objects.requireNonNull(appointmentType, "Appointment type cannot be null");
    }

    /**
     * Sets the notes for the appointment.
     * @param notes The new appointment notes.
     */
    public void setNotes(String notes) {
        this.notes = notes;
    }
    
    /**
     * Returns a string representation of the appointment details.
     * @return A formatted string with appointment details.
     */
    @Override
    public String toString() {
        return String.format(
            "Appointment Details:%n" +
            "   Appointment ID: %s%n" +
            "   Pet ID: %s%n" +
            "   Date: %s%n" +
            "   Time: %s%n" +
            "   Type: %s%n" +
            "   Notes: %s",
            appointmentID, petID, appointmentDate, appointmentTime, appointmentType, notes
        );
    }
}

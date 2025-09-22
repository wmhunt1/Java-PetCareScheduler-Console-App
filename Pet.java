import java.io.*;
import java.util.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Date;

class Pet implements Serializable {

    // Unique serial version ID for serialization compatibility
    private static final long serialVersionUID = 1L;

    // Attributes
    private String petID; // Unique Pet ID
    private String name;
    private String speciesBreed;
    private int age;
    private String ownerName;
    private String contactInfo;
    private Date registrationDate; // Intentionally immutable after creation
    private List<Appointment> appointments; // List of appointments

    // Constructor
    public Pet(String petID, String name, String speciesBreed, int age, String ownerName, String contactInfo) {
        this.petID = petID;
        this.name = name;
        this.speciesBreed = speciesBreed;
        this.age = age;
        this.ownerName = ownerName;
        this.contactInfo = contactInfo;
        this.registrationDate = new Date(); // Sets the registration date to the current date and time
        this.appointments = new ArrayList<>();
    }

    // Getters and Setters
    public String getPetID() {
        return petID;
    }

    public void setPetID(String petID) {
        this.petID = petID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpeciesBreed() {
        return speciesBreed;
    }

    public void setSpeciesBreed(String speciesBreed) {
        this.speciesBreed = speciesBreed;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public Date getRegistrationDate() {
        return registrationDate;
    }

    /**
     * Returns an unmodifiable view of the appointments list to prevent external modification.
     * To add a new appointment, use the addAppointment() method.
     */
    public List<Appointment> getAppointments() {
        return Collections.unmodifiableList(appointments);
    }

    // Method to add a new appointment
    public void addAppointment(Appointment appointment) {
        this.appointments.add(appointment);
    }
    
    // Method to display pet details
    @Override
    public String toString() {
        return "Pet Details:\n" +
                "   Pet ID: " + petID + "\n" +
                "   Name: " + name + "\n" +
                "   Species/Breed: " + speciesBreed + "\n" +
                "   Age: " + age + "\n" +
                "   Owner: " + ownerName + "\n" +
                "   Contact: " + contactInfo + "\n" +
                "   Registration Date: " + registrationDate;
    }
}
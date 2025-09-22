import java.io.*;
import java.util.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Date;
import java.util.regex.Pattern;

/**
 * Main app to run the Pet Care Scheduler Tracker.
 */
public class PetCareScheduler {
    private static Scanner scanner = new Scanner(System.in);
    private static Map<String, Pet> pets = new HashMap<>();
    private static Map<String, Appointment> appointments = new HashMap<>();
    private static final Set<String> VALID_APPOINTMENT_TYPES = new HashSet<>(Arrays.asList(
        "Check-up", "Vaccination", "Grooming", "Surgery", "Emergency"
    ));
    private static final String DATA_FILE = "pet_data.dat";
    
    public static void main(String[] args) {
        loadDataFromFile();
        boolean running = true;
        while (running) {
            System.out.println("\n=== Pet Care Scheduler Tracker ===");
            System.out.println("1. Register Pet");
            System.out.println("2. Schedule Appointment");
            System.out.println("3. Display Data");
            System.out.println("4. Generate Records");
            System.out.println("5. Save & Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    registerPet();
                    break;
                case "2":
                    scheduleAppointment();
                    break;
                case "3":
                    displayRecords();
                    break;
                case "4":
                    generateRecords();
                    break;
                case "5":
                    storeData();
                    running = false;
                    System.out.println("Closing application!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1-5.");
            }
        }
    }

    /**
     * Handles the registration of a new pet.
     * Prompts the user for pet details and creates a new Pet object.
     */
    private static void registerPet() {
        System.out.println("\n--- Register a New Pet ---");
        System.out.print("Enter Pet ID: ");
        String petID = scanner.nextLine();

        // Check if a pet with the same ID already exists
        if (pets.containsKey(petID)) {
            System.out.println("Error: A pet with this ID already exists. Please use a unique ID.");
            return;
        }

        String name = "";
        while (name.trim().isEmpty()) {
            System.out.print("Enter Pet's Name: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Pet's name cannot be empty. Please try again.");
            }
        }

        String speciesBreed = "";
        while (speciesBreed.trim().isEmpty()) {
            System.out.print("Enter Species/Breed: ");
            speciesBreed = scanner.nextLine().trim();
            if (speciesBreed.isEmpty()) {
                System.out.println("Species/Breed cannot be empty. Please try again.");
            }
        }

        int age = -1;
        while (age < 0 || age > 100) {
            try {
                System.out.print("Enter Pet's Age (0-100): ");
                age = Integer.parseInt(scanner.nextLine());
                if (age < 0 || age > 100) {
                    System.out.println("Age must be between 0 and 100. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input for age. Please enter a number.");
                age = -1; // Reset age to trigger loop again
            }
        }

        String ownerName = "";
        while (ownerName.trim().isEmpty()) {
            System.out.print("Enter Owner's Name: ");
            ownerName = scanner.nextLine().trim();
            if (ownerName.isEmpty()) {
                System.out.println("Owner's name cannot be empty. Please try again.");
            }
        }

        String contactInfo = "";
        boolean validContact = false;
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        String phoneRegex = "^\\+?[0-9\\s-]{7,15}$";
        Pattern emailPattern = Pattern.compile(emailRegex);
        Pattern phonePattern = Pattern.compile(phoneRegex);

        while (!validContact) {
            System.out.print("Enter Owner's Contact Info (email or phone): ");
            contactInfo = scanner.nextLine().trim();
            if (contactInfo.isEmpty()) {
                System.out.println("Contact info cannot be empty. Please try again.");
            } else if (emailPattern.matcher(contactInfo).matches() || phonePattern.matcher(contactInfo).matches()) {
                validContact = true;
            } else {
                System.out.println("Invalid contact format. Please enter a valid email or phone number.");
            }
        }

        // Create the new Pet object and add it to the map
        Pet newPet = new Pet(petID, name, speciesBreed, age, ownerName, contactInfo);
        pets.put(petID, newPet);
        storeData(); // Persist data after successful registration

        System.out.println("Pet successfully registered!");
    }

    /**
     * Handles scheduling an appointment for an existing pet with validations.
     */
    private static void scheduleAppointment() {
        System.out.println("\n--- Schedule an Appointment ---");
        System.out.print("Enter Pet ID for the appointment: ");
        String petID = scanner.nextLine();

        if (!pets.containsKey(petID)) {
            System.out.println("Error: Pet with ID '" + petID + "' does not exist. Please register the pet first.");
            return;
        }

        LocalDate appointmentDate = null;
        try {
            System.out.print("Enter appointment date (YYYY-MM-DD): ");
            String dateString = scanner.nextLine();
            appointmentDate = LocalDate.parse(dateString);

            if (appointmentDate.isBefore(LocalDate.now())) {
                System.out.println("Error: Appointment date cannot be in the past. Please enter a future date.");
                return;
            }
        } catch (DateTimeParseException e) {
            System.out.println("Error: Invalid date format. Please use YYYY-MM-DD.");
            return;
        }

        LocalTime appointmentTime = null;
        try {
            System.out.print("Enter appointment time (HH:mm): ");
            String timeString = scanner.nextLine();
            appointmentTime = LocalTime.parse(timeString);
        } catch (DateTimeParseException e) {
            System.out.println("Error: Invalid time format. Please use HH:mm.");
            return;
        }

        System.out.println("Valid appointment types are: " + VALID_APPOINTMENT_TYPES);
        System.out.print("Enter appointment type: ");
        String appointmentType = scanner.nextLine();

        if (!VALID_APPOINTMENT_TYPES.contains(appointmentType)) {
            System.out.println("Error: Invalid appointment type. Please choose from the valid types listed.");
            return;
        }

        // Prompt for notes
        System.out.print("Enter any notes for this appointment (press Enter for none): ");
        String notes = scanner.nextLine();

        // Generate a unique appointment ID
        String appointmentID = UUID.randomUUID().toString();

        // Create the new appointment object, including notes
        Appointment newAppointment = new Appointment(appointmentID, petID, appointmentDate, appointmentTime, appointmentType, notes);

        // Add the appointment to the main map
        appointments.put(appointmentID, newAppointment);

        // Add the appointment to the specific pet's list
        pets.get(petID).addAppointment(newAppointment);

        System.out.println("Appointment successfully scheduled!");
        System.out.println(newAppointment);
        storeData(); // Persist data after successful appointment scheduling
    }

    /**
     * Stores the pets and appointments data to a file using serialization.
     */
    private static void storeData() {
        System.out.println("\n--- Storing Data to File ---");
        // Add an explicit check before writing to avoid saving an empty file
        if (pets == null || pets.isEmpty()) {
            System.out.println("No pet data to save. Skipping file write.");
            return;
        }
        
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(pets);
            oos.writeObject(appointments);
            System.out.println("Data stored successfully to " + DATA_FILE);
        } catch (NotSerializableException e) {
            System.err.println("Error: An object in the data is not serializable. " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error storing data: " + e.getMessage());
        }
    }

    /**
     * Loads the pets and appointments data from a file using deserialization.
     */
    @SuppressWarnings("unchecked") // Suppresses unchecked cast warning when reading the object
    private static void loadDataFromFile() {
        System.out.println("--- Loading Data from File ---");
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            Object readPets = ois.readObject();
            Object readAppointments = ois.readObject();

            // Validate that the read objects are of the expected HashMap type
            if (readPets instanceof Map<?, ?> && readAppointments instanceof Map<?, ?>) {
                // Perform a more specific type check for the contents of the maps
                if (((Map<?, ?>) readPets).values().stream().allMatch(Pet.class::isInstance) &&
                    ((Map<?, ?>) readAppointments).values().stream().allMatch(Appointment.class::isInstance)) {
                    
                    pets = (Map<String, Pet>) readPets;
                    appointments = (Map<String, Appointment>) readAppointments;
                    System.out.println("Data loaded successfully from " + DATA_FILE);
                } else {
                    System.out.println("Error: Data file contains invalid content (unexpected object types). Starting with empty records.");
                    pets.clear();
                    appointments.clear();
                }
            } else {
                System.out.println("Error: Data file contains invalid content (not a HashMap). Starting with empty records.");
                pets.clear();
                appointments.clear();
            }
        } catch (FileNotFoundException e) {
            System.out.println("No data file found. Starting with empty records.");
        } catch (ClassCastException e) {
            System.out.println("Error: A problem occurred during type casting. The data file might be corrupted. " + e.getMessage());
            pets.clear();
            appointments.clear();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
            pets.clear();
            appointments.clear();
        }
    }
    
    /**
     * Provides a menu to display various pet and appointment records.
     */
    private static void displayRecords() {
        boolean backToMainMenu = false;
        while (!backToMainMenu) {
            System.out.println("\n--- Display Records Menu ---");
            System.out.println("a. Display all registered pets");
            System.out.println("b. Display all appointments for a specific pet");
            System.out.println("c. Display upcoming appointments for all pets");
            System.out.println("d. Display past appointment history for all pets");
            System.out.println("e. Back to Main Menu");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().toLowerCase();

            switch (choice) {
                case "a":
                    displayAllPets();
                    break;
                case "b":
                    displayAppointmentsForPet();
                    break;
                case "c":
                    displayUpcomingAppointments();
                    break;
                case "d":
                    displayPastAppointments();
                    break;
                case "e":
                    backToMainMenu = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please select a, b, c, d, or e.");
            }
        }
    }

    /**
     * Displays all registered pets.
     */
    private static void displayAllPets() {
        System.out.println("\n--- All Registered Pets ---");
        if (pets.isEmpty()) {
            System.out.println("No pets have been registered yet.");
        } else {
            pets.values().forEach(System.out::println);
        }
    }

    /**
     * Displays all appointments for a specific pet.
     */
    private static void displayAppointmentsForPet() {
        System.out.println("\n--- Appointments for a Specific Pet ---");
        System.out.print("Enter Pet ID: ");
        String petID = scanner.nextLine();

        Pet pet = pets.get(petID);
        if (pet == null) {
            System.out.println("Error: Pet with ID '" + petID + "' does not exist.");
            return;
        }

        if (pet.getAppointments().isEmpty()) {
            System.out.println("No appointments found for this pet.");
        } else {
            pet.getAppointments().forEach(System.out::println);
        }
    }

    /**
     * Displays all upcoming appointments for all pets.
     */
    private static void displayUpcomingAppointments() {
        System.out.println("\n--- Upcoming Appointments ---");
        List<Appointment> upcoming = appointments.values().stream()
                .filter(a -> !a.getAppointmentDate().isBefore(LocalDate.now()))
                .sorted(Comparator.comparing(Appointment::getAppointmentDate).thenComparing(Appointment::getAppointmentTime))
                .collect(Collectors.toList());

        if (upcoming.isEmpty()) {
            System.out.println("No upcoming appointments found.");
        } else {
            upcoming.forEach(System.out::println);
        }
    }

    /**
     * Displays past appointment history for all pets.
     */
    private static void displayPastAppointments() {
        System.out.println("\n--- Past Appointment History ---");
        List<Appointment> past = appointments.values().stream()
                .filter(a -> a.getAppointmentDate().isBefore(LocalDate.now()))
                .sorted(Comparator.comparing(Appointment::getAppointmentDate).thenComparing(Appointment::getAppointmentTime))
                .collect(Collectors.toList());
        
        if (past.isEmpty()) {
            System.out.println("No past appointments found.");
        } else {
            past.forEach(System.out::println);
        }
    }
    
    /**
     * Provides a menu for generating various reports.
     */
    private static void generateRecords() {
        boolean backToMainMenu = false;
        while (!backToMainMenu) {
            System.out.println("\n--- Generate Records Menu ---");
            System.out.println("a. Pets with upcoming appointments in the next week");
            System.out.println("b. Pets overdue for a vet visit (no vet visit in the last 6 months)");
            System.out.println("c. Back to Main Menu");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim().toLowerCase();

            switch (choice) {
                case "a":
                    generateUpcomingAppointmentsReport();
                    break;
                case "b":
                    generateOverdueVetVisitReport();
                    break;
                case "c":
                    backToMainMenu = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please select a, b, or c.");
            }
        }
    }

    /**
     * Generates a report of pets with appointments in the next 7 days.
     */
    private static void generateUpcomingAppointmentsReport() {
        System.out.println("\n--- Upcoming Appointments in the Next Week ---");
        LocalDate today = LocalDate.now();
        LocalDate nextWeek = today.plusWeeks(1);

        // Filter appointments that are on or after today and strictly before the date one week from today.
        // This ensures the report covers a full seven-day period.
        List<Appointment> upcoming = appointments.values().stream()
                .filter(a -> !a.getAppointmentDate().isBefore(today) && a.getAppointmentDate().isBefore(nextWeek.plusDays(1)))
                .sorted(Comparator.comparing(Appointment::getAppointmentDate).thenComparing(Appointment::getAppointmentTime))
                .collect(Collectors.toList());

        if (upcoming.isEmpty()) {
            System.out.println("No upcoming appointments found for the next week.");
        } else {
            upcoming.forEach(a -> {
                Pet pet = pets.get(a.getPetID());
                System.out.println("Pet: " + pet.getName() + " (ID: " + pet.getPetID() + "), Owner: " + pet.getOwnerName());
                System.out.println("  Appointment: " + a.getAppointmentType() + " on " + a.getAppointmentDate() + " at " + a.getAppointmentTime());
            });
        }
    }

    /**
     * Generates a report of pets overdue for a vet visit (no check-up in the last 6 months).
     */
    private static void generateOverdueVetVisitReport() {
        System.out.println("\n--- Pets Overdue for a Vet Visit (No Check-up in last 6 months) ---");
        LocalDate sixMonthsAgo = LocalDate.now().minusMonths(6);
        
        List<Pet> overduePets = new ArrayList<>();
        
        for (Pet pet : pets.values()) {
            boolean hasRecentCheckup = pet.getAppointments().stream()
                    .filter(a -> "Check-up".equals(a.getAppointmentType()))
                    .anyMatch(a -> !a.getAppointmentDate().isBefore(sixMonthsAgo));
            
            if (!hasRecentCheckup) {
                overduePets.add(pet);
            }
        }
        
        if (overduePets.isEmpty()) {
            System.out.println("All registered pets have had a check-up within the last 6 months.");
        } else {
            overduePets.forEach(pet -> {
                System.out.println("Pet: " + pet.getName() + " (ID: " + pet.getPetID() + "), Owner: " + pet.getOwnerName());
            });
        }
    }
}
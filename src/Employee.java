/**
 * A member of staff who operates an attraction in the theme park.
 *
 * <p>A staff member is identified by a numeric-only ID, and also holds a name,
 * an age and a department that describes the kind of work they do (for example a
 * senior ride operator or a show host). Fields are kept {@code private} and
 * are only reachable through validated getters and setters, so external code
 * can never put a staff object into an invalid state.</p>
 */
public class Employee {

    /** Numeric-only identifier of the staff member, for example "101". */
    private final String id;

    /** Full name of the staff member, for example "Jack Wilson". */
    private String name;

    /** Age of the staff member in years. */
    private int age;

    /** Department / position of the staff member, for example "Senior Technician". */
    private final String department;

    /**
     * Creates a staff member with all details supplied, after validation.
     *
     * @param id   numeric-only identifier; must contain digits only
     * @param name full name; must not be blank
     * @param age  age in years; must be between 16 and 100
     * @param department job department / position; must not be blank
     * @throws IllegalArgumentException if any detail is invalid
     */
    public Employee(String id, String name, int age, String department) {
        if (id == null || !isDigitsOnly(id)) {
            throw new IllegalArgumentException("Employee ID must contain digits only.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name must not be blank.");
        }
        if (age < 16 || age > 100) {
            throw new IllegalArgumentException("Employee age must be between 16 and 100.");
        }
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee department must not be blank.");
        }
        this.id = id.trim();
        this.name = name.trim();
        this.age = age;
        this.department = department.trim();
    }

    /**
     * Creates a staff member with the default department "Trainee".
     *
     * @param id   numeric-only identifier
     * @param name full name
     * @param age  age in years
     */
    public Employee(String id, String name, int age) {
        this(id, name, age, "Trainee");
    }

    /**
     * Checks whether a text contains digits only.
     *
     * @param text the text to check
     * @return {@code true} if every character is a digit and the text is not empty
     */
    private static boolean isDigitsOnly(String text) {
        if (text == null || text.isEmpty()) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isDigit(text.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * Returns the staff ID.
     *
     * @return numeric-only ID
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the staff name.
     *
     * @return full name
     */
    public String getName() {
        return name;
    }

    /**
     * Updates the staff name, keeping the object valid.
     *
     * @param name new full name; must not be blank
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name must not be blank.");
        }
        this.name = name.trim();
    }

    /**
     * Returns the staff age.
     *
     * @return age in years
     */
    public int getAge() {
        return age;
    }

    /**
     * Updates the staff age, keeping the object valid.
     *
     * @param age new age; must be between 16 and 100
     */
    public void setAge(int age) {
        if (age < 16 || age > 100) {
            throw new IllegalArgumentException("Employee age must be between 16 and 100.");
        }
        this.age = age;
    }

    /**
     * Returns the staff department.
     *
     * @return job department / position
     */
    public String getDepartment() {
        return department;
    }

    /**
     * Carries out an inspection on anything that is {@link InspectableItem}. The
     * item is closed while the inspection is underway, the outcome is
     * recorded, and the item is reopened afterwards. The same method works for
     * a ride and a toilet because both honour the shared contract.
     *
     * @param item    the inspectable ride, toilet or other facility
     * @param outcome the inspection outcome to record
     * @return a log message describing the inspection
     */
    public String performInspection(InspectableItem item, String outcome) {
        if (item == null) {
            return "WARNING: " + name + " could not inspect: the item is missing.";
        }
        item.closeForInspection();
        String statusDuringInspection = item.isClosedForInspection() ? "closed" : "open";
        item.recordInspectionResult(outcome);
        item.reopenAfterInspection();
        return "SUCCESS: " + name + " completed an inspection. Status during inspection: "
                + statusDuringInspection + ". Outcome: " + outcome + ".";
    }

    /**
     * Two staff members are considered the same person when they share the
     * same numeric ID.
     *
     * @param o the object to compare against
     * @return {@code true} if both staff members have the same ID
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || !(o instanceof Employee)) {
            return false;
        }
        Employee other = (Employee) o;
        return this.id.equals(other.id);
    }

    /**
     * Returns a hash code based on the ID, matching the {@link #equals(Object)}
     * contract.
     *
     * @return ID-based hash code
     */
    @Override
    public int hashCode() {
        return id.hashCode();
    }

    /**
     * {@inheritDoc}
     *
     * @return all staff details in readable form
     */
    @Override
    public String toString() {
        return "Employee ID: " + id
                + " | Name: " + name
                + " | Age: " + age
                + " | Department: " + department;
    }
}



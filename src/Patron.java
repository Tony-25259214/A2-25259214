/**
 * A visitor who comes to the theme park to join attractions.
 *
 * <p>A visitor has a numeric-only ID, a name, an age and a preference
 * (Thrill, Family or Relaxed). The class implements {@link Comparable} so a
 * collection of visitors can be ordered by age directly. Two visitor objects
 * are recognised as the same person when their IDs match, which lets the park
 * count a repeat visitor only once.</p>
 */
public class Patron implements Comparable<Patron> {

    /** Numeric-only identifier of the visitor, for example "501". */
    private final String id;

    /** Full name of the visitor. */
    private final String name;

    /** Age of the visitor in years. */
    private final int age;

    /** Preference type: "Thrill", "Family" or "Relaxed". */
    private final String preference;

    /**
     * Creates a visitor after validating the details.
     *
     * @param id         numeric-only identifier; digits only
     * @param name       full name; must not be blank
     * @param age        age in years; between 0 and 120
     * @param preference preference; must not be blank
     * @throws IllegalArgumentException if any detail is invalid
     */
    public Patron(String id, String name, int age, String preference) {
        if (id == null || !isDigitsOnly(id)) {
            throw new IllegalArgumentException("Patron ID must contain digits only.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Patron name must not be blank.");
        }
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Patron age must be between 0 and 120.");
        }
        if (preference == null || preference.trim().isEmpty()) {
            throw new IllegalArgumentException("Preference type must not be blank.");
        }
        this.id = id.trim();
        this.name = name.trim();
        this.age = age;
        this.preference = preference.trim();
    }

    /**
     * Creates a visitor with the default preference "Thrill".
     *
     * @param id   numeric-only identifier
     * @param name full name
     * @param age  age in years
     */
    public Patron(String id, String name, int age) {
        this(id, name, age, "Thrill");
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
     * Returns the visitor ID.
     *
     * @return numeric-only ID
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the visitor name.
     *
     * @return full name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the visitor age.
     *
     * @return age in years
     */
    public int getAge() {
        return age;
    }

    /**
     * Returns the preference.
     *
     * @return preference
     */
    public String getPreference() {
        return preference;
    }

    /**
     * Orders visitors by age, youngest first. IDs break any age tie so the
     * ordering stays deterministic.
     *
     * @param other the visitor to compare against
     * @return negative, zero or positive as this visitor is younger, the same
     *         age, or older than the other
     */
    @Override
    public int compareTo(Patron other) {
        int byAge = Integer.compare(this.age, other.age);
        if (byAge != 0) {
            return byAge;
        }
        return this.id.compareTo(other.id);
    }

    /**
     * Two visitors are the same person when they share the same numeric ID.
     *
     * @param o the object to compare against
     * @return {@code true} if both visitors have the same ID
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || !(o instanceof Patron)) {
            return false;
        }
        Patron other = (Patron) o;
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
     * @return all visitor details in readable form
     */
    @Override
    public String toString() {
        return "Patron ID: " + id
                + " | Name: " + name
                + " | Age: " + age
                + " | Preference: " + preference;
    }
}



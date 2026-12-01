/**
 * A show attraction, such as a live stage performance.
 *
 * <p>A show extends {@link Venue} but does <em>not</em> implement
 * {@link InspectableItem}: performers on a stage need no technical safety
 * inspection. Unlike a ride, a show runs whether or not anyone is waiting - a
 * performance goes ahead even to an empty house, and an empty performance
 * still counts as one cycle.</p>
 */
public class ShowAttraction extends Venue {

    /** Format of the show, for example "Comedy" or "Music". */
    private final String format;

    /**
     * Creates a show with its core details and format.
     *
     * @param id               numeric-only identifier
     * @param name             display name
     * @param capacityPerCycle maximum audience per performance
     * @param format            show format; must not be blank
     */
    public ShowAttraction(String id, String name, int capacityPerCycle, String format) {
        super(id, name, capacityPerCycle);
        if (format == null || format.trim().isEmpty()) {
            throw new IllegalArgumentException("ShowAttraction format must not be blank.");
        }
        this.format = format.trim();
    }

    /**
     * {@inheritDoc}
     *
     * @return {@code true}: a show runs even to an empty house
     */
    @Override
    protected boolean runsToEmptyHouse() {
        return true;
    }

    /**
     * {@inheritDoc}
     *
     * @return the label "Show"
     */
    @Override
    public String getKind() {
        return "Show";
    }

    /**
     * Returns the show format.
     *
     * @return format
     */
    public String getFormat() {
        return format;
    }

    /**
     * {@inheritDoc}
     *
     * @return show details plus format
     */
    @Override
    public String toString() {
        return commonDetails() + " | Format: " + format;
    }
}



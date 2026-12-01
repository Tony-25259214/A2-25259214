import java.util.Comparator;

/**
 * Orders visitors first by name, then by preference for visitors who share
 * the same name.
 *
 * <p>This second ordering is fully independent of age, so it cannot rely on
 * the {@link Comparable} ordering built into {@link Patron}. A dedicated
 * {@link Comparator} supplies this alternative ordering instead.</p>
 */
public class NameThenPreferenceComparator implements Comparator<Patron> {

    /**
     * Compares two visitors by name, breaking ties with preference.
     *
     * @param first  first visitor
     * @param second second visitor
     * @return negative, zero or positive according to the name then preference order
     */
    @Override
    public int compare(Patron first, Patron second) {
        int byName = first.getName().compareToIgnoreCase(second.getName());
        if (byName != 0) {
            return byName;
        }
        return first.getPreference().compareTo(second.getPreference());
    }
}



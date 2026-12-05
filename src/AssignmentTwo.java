import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Demonstration class for the PROG2004 Assessment 2 theme park system.
 *
 * <p>The {@code main} method acts as a short, scripted simulation standing in
 * for real users and staff. It creates objects and exercises their behaviour
 * in eight independent segments (Part 1 to Part 8), printing every result to
 * the console. Normal cases and refusal / error cases are both shown.</p>
 *
 * <h2>Submission details</h2>
 * <ul>
 *     <li>Name: Tony</li>
 *     <li>SCU account: 25259214</li>
 *     <li>GitHub repository link: https://github.com/Tony-25259214/A2-25259214</li>
 *     <li>Demonstration video link (SCU OneDrive share): https://scuonline-my.sharepoint.com/:v:/g/personal/t_shan_10_student_scu_edu_au/IQBspYKIC7_IRaTF7ib3waVRAWRX93B5CEv1lLqn9i_lCn8?nav=eyJyZWZlcnJhbEluZm8iOnsicmVmZXJyYWxBcHAiOiJPbmVEcml2ZUZvckJ1c2luZXNzIiwicmVmZXJyYWxBcHBQbGF0Zm9ybSI6IldlYiIsInJlZmVycmFsTW9kZSI6InZpZXciLCJyZWZlcnJhbFZpZXciOiJNeUZpbGVzTGlua0NvcHkifX0&e=FwFXBj</li>
 * </ul>
 *
 * <p>GenAI declaration: I acknowledge that I have used Generative AI tools
 * to complete this assessment in accordance with the conditions outlined in
 * the Assessment Brief. I used Doubao to research ideas, assist with learning
 * the course concepts, and assist with debugging my code.</p>
 */
public class AssignmentTwo {

    /**
     * Runs the eight demonstration segments in order.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        part1People();
        part2Venues();
        part3WaitingLine();
        part4History();
        part5Operating();
        part6ThemePark();
        part7BackupRestore();
        part8Concurrency();
    }

    // ==================================================================
    // Part 1 - Modelling the park's people
    // ==================================================================

    /**
     * Creates staff and visitors, prints all their details, and shows that
     * visitors can be ordered by age.
     */
    private static void part1People() {
        printHeader("PART 1 - Employee and visitors");

        Employee alice = new Employee("101", "Oscar Grant", 40, "Senior Operator");
        Employee ben = new Employee("102", "Nina Walsh", 26, "Stage Host");
        System.out.println(alice);
        System.out.println(ben);
        System.out.println();

        List<Patron> visitors = new ArrayList<>();
        visitors.add(new Patron("501", "Ruby Frost", 10, "Family"));
        visitors.add(new Patron("502", "Hugo Pierce", 32, "Thrill"));
        visitors.add(new Patron("503", "Marion Blake", 68, "Relaxed"));
        visitors.add(new Patron("504", "Iris Quinn", 7, "Family"));

        System.out.println("Patrons before sorting:");
        for (Patron visitor : visitors) {
            System.out.println("  " + visitor);
        }

        Collections.sort(visitors);
        System.out.println("\nPatrons sorted by age (youngest first):");
        for (Patron visitor : visitors) {
            System.out.println("  " + visitor);
        }
        System.out.println();
    }

    // ==================================================================
    // Part 2 - Modelling the park's attractions
    // ==================================================================

    /**
     * Creates a ride, a show and a toilet; assigns and removes an operator;
     * has a staff member inspect the ride and the toilet, recording the outcome
     * and showing the item is closed during the inspection.
     */
    private static void part2Venues() {
        printHeader("PART 2 - Venues and inspectable items");

        Employee inspector = new Employee("103", "Derek Cole", 43, "Safety Inspector");
        RideAttraction coaster = new RideAttraction("R101", "Iron Thunder Coaster", 4);
        ShowAttraction magicShowAttraction = new ShowAttraction("S201", "Laugh Factory Theatre", 6, "Comedy");
        Washroom toilet = new Washroom("T301", "Maple Court Washroom");

        System.out.println(coaster);
        System.out.println(magicShowAttraction);
        System.out.println(toilet);
        System.out.println();

        // Assign and then remove an operator.
        Employee operator = new Employee("101", "Oscar Grant", 40, "Senior Operator");
        System.out.println(coaster.assignOperator(operator));
        System.out.println(coaster.removeOperator());
        System.out.println();

        // Inspect a ride and a toilet through the shared InspectableItem contract.
        System.out.println(inspector.performInspection(coaster, "Passed - all safety checks OK"));
        System.out.println(inspector.performInspection(toilet, "Passed - clean and stocked"));
        System.out.println();

        System.out.println("After inspection:");
        System.out.println(coaster);
        System.out.println(toilet);
        System.out.println();
    }

    // ==================================================================
    // Part 3 - The waiting line
    // ==================================================================

    /**
     * Adds several visitors to an attraction's line, displays the line, removes
     * the next visitor to be served, and displays the line again.
     */
    private static void part3WaitingLine() {
        printHeader("PART 3 - Waiting line");

        RideAttraction ride = new RideAttraction("R102", "Dodgem Arena", 3);
        ride.assignOperator(new Employee("101", "Oscar Grant", 40, "Trainee"));

        ride.addToQueue(new Patron("501", "Ruby Frost", 10, "Family"));
        ride.addToQueue(new Patron("502", "Hugo Pierce", 32, "Thrill"));
        ride.addToQueue(new Patron("503", "Marion Blake", 68, "Relaxed"));
        ride.displayWaitingLine();

        System.out.println();
        ride.removeNextPatron();
        ride.displayWaitingLine();
        System.out.println();
    }

    // ==================================================================
    // Part 4 - The visit history
    // ==================================================================

    /**
     * Records several visitors in the history, checks whether a given visitor
     * appears, reports the count, and displays the history in both orders.
     */
    private static void part4History() {
        printHeader("PART 4 - Visit history");

        ShowAttraction show = new ShowAttraction("S202", "Grand Music Hall", 5, "Music");

        Patron jane = new Patron("502", "Hugo Pierce", 32, "Thrill");
        Patron john = new Patron("501", "Ruby Frost", 10, "Family");
        Patron sarah = new Patron("504", "Iris Quinn", 7, "Family");
        Patron mike = new Patron("503", "Marion Blake", 68, "Relaxed");

        show.recordServed(jane);
        show.recordServed(john);
        show.recordServed(sarah);
        show.recordServed(jane); // repeat visit by the same visitor

        System.out.println("Is Jane already served? " + show.hasServed(jane));
        System.out.println("Is Mike already served? " + show.hasServed(mike));
        System.out.println("Total served entries: " + show.servedCount());
        System.out.println();

        show.displayHistory();
        System.out.println();
        show.displayHistoryByAge();
        System.out.println();
        show.displayHistoryByNameThenPreference();
        System.out.println();
    }

    // ==================================================================
    // Part 5 - Operating an attraction
    // ==================================================================

    /**
     * Sets up rides and shows, assigns an operator and waiting visitors, runs
     * cycles, and shows the waiting line, history and cycle count before and
     * after. Includes a ride refusing on an empty queue or while closed for
     * inspection, and a show going ahead to an empty house.
     */
    private static void part5Operating() {
        printHeader("PART 5 - Operating attractions");

        Employee rideOperator = new Employee("101", "Oscar Grant", 40, "Trainee");
        Employee showOperator = new Employee("102", "Nina Walsh", 26, "Stage Host");

        RideAttraction coaster = new RideAttraction("R101", "Iron Thunder Coaster", 2);
        ShowAttraction magicShowAttraction = new ShowAttraction("S201", "Laugh Factory Theatre", 4, "Comedy");
        coaster.assignOperator(rideOperator);
        magicShowAttraction.assignOperator(showOperator);

        coaster.addToQueue(new Patron("501", "Ruby Frost", 10, "Family"));
        coaster.addToQueue(new Patron("502", "Hugo Pierce", 32, "Thrill"));
        coaster.addToQueue(new Patron("503", "Marion Blake", 68, "Relaxed"));
        magicShowAttraction.addToQueue(new Patron("504", "Iris Quinn", 7, "Family"));

        System.out.println("--- Before any cycle ---");
        coaster.displayWaitingLine();
        coaster.displayHistory();
        System.out.println("Coaster cycles: " + coaster.getCyclesRun());
        System.out.println();

        System.out.println("--- Running cycles ---");
        System.out.println(coaster.runCycle());
        System.out.println(magicShowAttraction.runCycle());
        System.out.println(coaster.runCycle());
        System.out.println();

        System.out.println("--- After cycles ---");
        coaster.displayWaitingLine();
        coaster.displayHistory();
        System.out.println("Coaster cycles: " + coaster.getCyclesRun());
        System.out.println("Magic show cycles: " + magicShowAttraction.getCyclesRun());
        System.out.println();

        System.out.println("--- Refusal and empty-house cases ---");
        // The coaster queue is now empty: a ride refuses to run.
        System.out.println(coaster.runCycle());

        // Close the ride for inspection: it refuses while closed.
        coaster.closeForInspection();
        System.out.println("Coaster closed for inspection? " + coaster.isClosedForInspection());
        System.out.println(coaster.runCycle());
        coaster.reopenAfterInspection();

        // A show runs even when nobody is waiting (empty house still counts).
        ShowAttraction emptyShowAttraction = new ShowAttraction("S203", "Bedtime Story Corner", 4, "Storytelling");
        emptyShowAttraction.assignOperator(showOperator);
        System.out.println(emptyShowAttraction.runCycle());
        System.out.println();
    }

    // ==================================================================
    // Part 6 - Managing the park
    // ==================================================================

    /**
     * Registers several attractions of different kinds, looks one up by ID,
     * reports each attraction's visitor count, and reports the number of
     * distinct visitors across the park.
     */
    private static void part6ThemePark() {
        printHeader("PART 6 - Managing the park");

        ThemePark park = new ThemePark();

        Employee op1 = new Employee("101", "Oscar Grant", 40, "Trainee");
        Employee op2 = new Employee("102", "Nina Walsh", 26, "Stage Host");

        RideAttraction coaster = new RideAttraction("R101", "Iron Thunder Coaster", 2);
        ShowAttraction magicShowAttraction = new ShowAttraction("S201", "Laugh Factory Theatre", 4, "Comedy");
        RideAttraction flume = new RideAttraction("R102", "Dodgem Arena", 3);
        coaster.assignOperator(op1);
        magicShowAttraction.assignOperator(op2);
        flume.assignOperator(op1);

        System.out.println(park.registerVenue(coaster));
        System.out.println(park.registerVenue(magicShowAttraction));
        System.out.println(park.registerVenue(flume));
        System.out.println();

        // One visitor attends two attractions; a second visitor repeats the coaster.
        Patron jane = new Patron("502", "Hugo Pierce", 32, "Thrill");
        Patron john = new Patron("501", "Ruby Frost", 10, "Family");
        Patron mike = new Patron("503", "Marion Blake", 68, "Relaxed");
        coaster.recordServed(jane);
        coaster.recordServed(john);
        coaster.recordServed(jane); // repeat on the same attraction = another seat
        magicShowAttraction.recordServed(jane);
        flume.recordServed(mike);

        Venue lookedUp = park.findById("S201");
        System.out.println("Looked up by ID S201: "
                + (lookedUp == null ? "not found" : lookedUp.getName()));
        System.out.println();

        park.reportSeatsServed();
        System.out.println("Distinct visitors admitted across the park: "
                + park.distinctAdmittedCount());
        System.out.println();
    }

    // ==================================================================
    // Part 7 - Backing up and restoring the park
    // ==================================================================

    /**
     * Builds a park with several attractions (each with waiting and served
     * visitors), saves it to storage, loads it into a fresh park and confirms
     * the attractions, operators and visitor details match. Also checks that
     * the program survives a missing or corrupted file.
     */
    private static void part7BackupRestore() {
        printHeader("PART 7 - Backup and restore");

        ThemePark original = new ThemePark();
        Employee op1 = new Employee("101", "Oscar Grant", 40, "Trainee");
        Employee op2 = new Employee("102", "Nina Walsh", 26, "Stage Host");

        RideAttraction coaster = new RideAttraction("R101", "Iron Thunder Coaster", 2);
        ShowAttraction magicShowAttraction = new ShowAttraction("S201", "Laugh Factory Theatre", 4, "Comedy");
        coaster.assignOperator(op1);
        magicShowAttraction.assignOperator(op2);
        original.registerVenue(coaster);
        original.registerVenue(magicShowAttraction);

        coaster.addToQueue(new Patron("501", "Ruby Frost", 10, "Family"));
        coaster.addToQueue(new Patron("502", "Hugo Pierce", 32, "Thrill"));
        coaster.recordServed(new Patron("503", "Marion Blake", 68, "Relaxed"));
        magicShowAttraction.addToQueue(new Patron("504", "Iris Quinn", 7, "Family"));
        magicShowAttraction.recordServed(new Patron("502", "Hugo Pierce", 32, "Thrill"));

        String backupFile = "park_backup.txt";
        ArchiveStore backup = new ArchiveStore();
        System.out.println(backup.saveToFile(original, backupFile));

        ThemePark restored = backup.loadFromFile(backupFile);
        System.out.println();
        compareThemeParks(original, restored);
        System.out.println();

        // A missing file must be reported gracefully, not crash the program.
        System.out.println("--- Missing file case ---");
        backup.loadFromFile("missing_backup.txt");
        System.out.println();

        // A corrupted file with a malformed line must skip the bad line and keep
        // the rest of the data.
        System.out.println("--- Corrupted file case ---");
        writeCorruptFile("corrupt_backup.txt");
        ThemePark corrupted = backup.loadFromFile("corrupt_backup.txt");
        System.out.println("Venues recovered from corrupted file: "
                + corrupted.getVenues().size());
        System.out.println();
    }

    /**
     * Compares the original and restored parks and prints whether their
     * operators, queue sizes and history sizes match.
     *
     * @param original park before backup
     * @param restored park loaded from storage
     */
    private static void compareThemeParks(ThemePark original, ThemePark restored) {
        System.out.println("Comparing original and restored park:");
        for (Venue source : original.getVenues()) {
            Venue copy = restored.findById(source.getId());
            if (copy == null) {
                System.out.println("  MISMATCH: " + source.getName() + " was not restored.");
                continue;
            }
            boolean operatorMatch = sameOperator(source, copy);
            boolean queueMatch = source.getWaitingLine().size() == copy.getWaitingLine().size();
            boolean historyMatch = source.getServedHistory().size() == copy.getServedHistory().size();
            System.out.println("  " + source.getKind() + " \"" + source.getName() + "\": "
                    + "operator=" + (operatorMatch ? "match" : "MISMATCH")
                    + ", queue=" + source.getWaitingLine().size() + "/" + copy.getWaitingLine().size()
                    + ", history=" + source.getServedHistory().size() + "/" + copy.getServedHistory().size()
                    + " -> " + (operatorMatch && queueMatch && historyMatch ? "MATCH" : "MISMATCH"));
        }
    }

    /**
     * Checks whether two attractions have the same operator name.
     *
     * @param a first attraction
     * @param b second attraction
     * @return {@code true} if operators match (or both are unassigned)
     */
    private static boolean sameOperator(Venue a, Venue b) {
        Employee opA = a.getOperator();
        Employee opB = b.getOperator();
        if (opA == null && opB == null) {
            return true;
        }
        return opA != null && opB != null && opA.equals(opB);
    }

    /**
     * Writes a small backup file that contains one well-formed attraction line
     * and two malformed lines, to demonstrate graceful recovery.
     *
     * @param filePath destination file path
     */
    private static void writeCorruptFile(String filePath) {
        try (java.io.BufferedWriter writer = new java.io.BufferedWriter(
                new java.io.FileWriter(filePath))) {
            writer.write("ATTR,RIDE,R901,Broken Coaster,2,1,109,Test Employee,30,Technician,");
            writer.newLine();
            writer.write("THIS LINE IS MALFORMED AND SHOULD BE SKIPPED");
            writer.newLine();
            writer.write("ATTR,SHOW,"); // too few fields
            writer.newLine();
        } catch (java.io.IOException e) {
            System.out.println("WARNING: Could not write corrupt file: " + e.getMessage());
        }
    }

    // ==================================================================
    // Part 8 - Running the park concurrently
    // ==================================================================

    /**
     * Runs several attractions at the same time with a thread pool, and keeps a
     * single park-wide total of visitors served. Waited until all attractions
     * have finished before reporting the final total.
     */
    private static void part8Concurrency() {
        printHeader("PART 8 - Running the park concurrently");

        ThemePark park = new ThemePark();
        Employee op1 = new Employee("101", "Oscar Grant", 40, "Trainee");
        Employee op2 = new Employee("102", "Nina Walsh", 26, "Stage Host");

        RideAttraction coaster = new RideAttraction("R101", "Iron Thunder Coaster", 3);
        ShowAttraction magicShowAttraction = new ShowAttraction("S201", "Laugh Factory Theatre", 3, "Comedy");
        coaster.assignOperator(op1);
        magicShowAttraction.assignOperator(op2);
        park.registerVenue(coaster);
        park.registerVenue(magicShowAttraction);

        coaster.addToQueue(new Patron("501", "Ruby Frost", 10, "Family"));
        coaster.addToQueue(new Patron("502", "Hugo Pierce", 32, "Thrill"));
        coaster.addToQueue(new Patron("503", "Marion Blake", 68, "Relaxed"));
        coaster.addToQueue(new Patron("504", "Iris Quinn", 7, "Family"));
        coaster.addToQueue(new Patron("505", "Theo Randall", 24, "Thrill"));
        magicShowAttraction.addToQueue(new Patron("506", "Wren Doyle", 17, "Relaxed"));
        magicShowAttraction.addToQueue(new Patron("507", "Simon Vance", 39, "Thrill"));
        magicShowAttraction.addToQueue(new Patron("508", "Pearl Norton", 30, "Relaxed"));
        magicShowAttraction.addToQueue(new Patron("509", "Gus Haynes", 8, "Family"));

        ExecutorService pool = Executors.newFixedThreadPool(2);

        // Each worker runs its attraction cycle by cycle until the queue settles,
        // adding the number served in each cycle to the shared park-wide total.
        pool.submit(new Runnable() {
            @Override
            public void run() {
                runVenueCycles(park, coaster, 5);
            }
        });
        pool.submit(new Runnable() {
            @Override
            public void run() {
                runVenueCycles(park, magicShowAttraction, 5);
            }
        });

        pool.shutdown();
        try {
            // Wait until every worker has finished before reading the total.
            boolean finished = pool.awaitTermination(10, TimeUnit.SECONDS);
            System.out.println("All workers finished: " + finished);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("WARNING: Concurrency demonstration was interrupted.");
        }

        int expected = 0;
        for (Venue attraction : park.getVenues()) {
            expected += attraction.servedCount();
        }
        System.out.println("ThemePark-wide total served (concurrent counter): " + park.getTotalServed());
        System.out.println("Sum of per-attraction served counts: " + expected);
        System.out.println("Counter matches per-attraction totals: "
                + (park.getTotalServed() == expected));
        System.out.println();
    }

    /**
     * Runs up to {@code maxCycles} cycles on one attraction and adds each
     * cycle's served visitors to the park-wide total.
     *
     * @param park       park holding the shared total
     * @param attraction attraction to operate
     * @param maxCycles  maximum cycles to attempt
     */
    private static void runVenueCycles(ThemePark park, Venue attraction, int maxCycles) {
        for (int i = 0; i < maxCycles; i++) {
            int before = attraction.servedCount();
            String result = attraction.runCycle();
            int served = attraction.servedCount() - before;
            park.addToTotal(served);
            System.out.println("[" + Thread.currentThread().getName() + "] " + result);
        }
    }

    /**
     * Prints a section header line for readable console output.
     *
     * @param title header text
     */
    private static void printHeader(String title) {
        System.out.println("=== " + title + " ===");
    }
}




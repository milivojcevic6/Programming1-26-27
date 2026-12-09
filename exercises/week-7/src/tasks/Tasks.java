package tasks;

/*
 * Week 7 - Tasks (Object-Oriented Programming Part 1)
 * Teden 7 - Naloge (Objektno usmerjeno programiranje - 1. del)
 *
 * Topics / Teme:
 *  - Classes, fields, constructors, and encapsulation
 *      (razredi, polja, konstruktorji in enkapsulacija)
 *  - Getters, setters with validation, and toString()
 *      (metode get/set s preverjanjem in metoda toString)
 *  - Static fields and methods vs instance members
 *      (staticna polja/metode proti primerkom razreda)
 *  - Composition and arrays of objects
 *      (kompozicija in tabele objektov)
 *
 * Implement the classes in package 'tasks' (ClockTime, Thermometer, Book, Song, Playlist)
 * and the array methods below marked with TODO, then run main to check your output.
 * Solutions / Resitve: package 'solutions' (TasksSolved.java)
 */
public class Tasks {

    public static void main(String[] args) {

        // ===== Task 1: ClockTime Class =====
        System.out.println("--- Task 1: ClockTime ---");
        ClockTime midnight = new ClockTime();
        ClockTime morning = new ClockTime(9);
        ClockTime meeting = new ClockTime(9, 5);
        ClockTime invalid = new ClockTime(25, 70);

        System.out.println(midnight);                         // Expected: 00:00
        System.out.println(morning);                          // Expected: 09:00
        System.out.println(meeting);                          // Expected: 09:05
        System.out.println(invalid);                          // Expected: 00:00
        System.out.println(morning.isEarlierThan(meeting));   // Expected: true

        ClockTime late = new ClockTime(23, 45);
        late.addMinutes(30);
        System.out.println(late);                             // Expected: 00:15
        late.setHours(99);
        System.out.println(late.getHours());                  // Expected: 0 (unchanged)


        // ===== Task 2: Thermometer Class =====
        System.out.println("\n--- Task 2: Thermometer ---");
        Thermometer t1 = new Thermometer();
        Thermometer t2 = new Thermometer(-300.0);
        System.out.println(t1 + " | freezing? " + t1.isFreezing()); // Expected: 0.0 C | freezing? true
        System.out.println(t2.getCelsius());                        // Expected: -273.15

        t1.setCelsius(25.0);
        System.out.println(t1.getFahrenheit());                     // Expected: 77.0
        t1.adjust(-30.0);
        System.out.println(t1 + " | freezing? " + t1.isFreezing()); // Expected: -5.0 C | freezing? true


        // ===== Task 3: Book Class & Static Counter =====
        System.out.println("\n--- Task 3: Book & Static Counter ---");
        System.out.println("Books created: " + Book.totalBooksCreated); // Expected: 0
        Book b1 = new Book("Clean Code", "Robert Martin", 464);
        Book b2 = new Book("Dune", "Frank Herbert", 688);
        Book b3 = new Book("The Hobbit", "J.R.R. Tolkien", 310);

        System.out.println(b1);                                         // Expected: "Clean Code" by Robert Martin (464 pages)
        System.out.println("Books created: " + Book.totalBooksCreated); // Expected: 3
        System.out.println(b1.borrow());                                // Expected: true
        System.out.println(b1.borrow());                                // Expected: false (already out)
        b1.returnBook();
        System.out.println(b1.isCheckedOut());                          // Expected: false


        // ===== Task 4: Processing Arrays of Books =====
        System.out.println("\n--- Task 4: Book Array Methods ---");
        b2.borrow();
        Book[] library = {b1, b2, b3};
        System.out.println("Longest: " + findLongestBook(library));         // Expected: "Dune" by Frank Herbert (688 pages)
        System.out.println("Available: " + countAvailableBooks(library));   // Expected: 2


        // ===== Task 5: Playlist & Song Composition =====
        System.out.println("\n--- Task 5: Playlist & Song ---");
        Playlist roadTrip = new Playlist("Road Trip", 3);
        System.out.println(roadTrip.addSong(new Song("Numb", "Linkin Park", 187)));         // Expected: true
        System.out.println(roadTrip.addSong(new Song("Bohemian Rhapsody", "Queen", 354)));  // Expected: true
        System.out.println(roadTrip.addSong(new Song("Africa", "Toto", 295)));              // Expected: true
        System.out.println(roadTrip.addSong(new Song("Overflow", "Artist", 200)));          // Expected: false (full!)

        System.out.println("Count: " + roadTrip.getSongCount());            // Expected: 3
        System.out.println("Total duration: " + roadTrip.getTotalDuration()); // Expected: 836
        System.out.println("Longest song: " + roadTrip.findLongestSong());  // Expected: Bohemian Rhapsody - Queen (354s)
    }

    /**
     * Task 4a: Return the Book with the largest number of pages in 'books'.
     * If 'books' is null or empty, return null.
     */
    public static Book findLongestBook(Book[] books) {
        // TODO
        return null;
    }

    /**
     * Task 4b: Return how many books in 'books' are currently available (not checked out).
     * Ignore any null elements in the array.
     */
    public static int countAvailableBooks(Book[] books) {
        // TODO
        return 0;
    }
}

import java.util.*;  
import java.time.*;  
import java.time.format.*; 

class Event {
    String name;
    LocalTime time;

    Event(String name, LocalTime time) {
        this.name = name;
        this.time = time;
    }
}

public class EventReminder {
    static PriorityQueue<Event> pq = new PriorityQueue<>(
        (a, b) -> a.time.compareTo(b.time)
    );

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
    
        new Thread(() -> autoReminder()).start();

        while (true) {
            System.out.println("\n1. Add Event");
            System.out.println("2. View Next Reminder");
            System.out.println("3. View All Events");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            if (!sc.hasNextInt()) break;
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) addEvent();
            else if (ch == 2) nextReminder();
            else if (ch == 3) viewAll();
            else if (ch == 4) break;
        }
    }

    static void addEvent() {
        System.out.print("Event Name: ");
        String name = sc.nextLine();

        System.out.print("Enter time (HH:mm): ");
        String t = sc.nextLine();

        LocalTime time = LocalTime.parse(t, DateTimeFormatter.ofPattern("HH:mm"));

        synchronized (pq) {
            pq.add(new Event(name, time));
        }
        System.out.println("Event added!");
    }

    static void nextReminder() {
        if (pq.isEmpty()) {
            System.out.println("No events.");
            return;
        }
        Event e = pq.peek();
        System.out.println("Next Event: " + e.name + " at " + e.time);
    }

    static void viewAll() {
        if (pq.isEmpty()) {
            System.out.println("No events.");
            return;
        }
        for (Event e : pq) {
            System.out.println(e.name + " at " + e.time);
        }
    }

    static void autoReminder() {
        try {
            while (true) {
                Event e = null;

                synchronized (pq) {
                    if (!pq.isEmpty()) {
                        e = pq.peek();
                    }
                }

                if (e != null) {
                    LocalTime now = LocalTime.now();
                    if (!now.isBefore(e.time)) {
                        System.out.println("\n REMINDER: Event occurred -> " + e.name + " at " + e.time);

                        synchronized (pq) {
                            pq.poll(); 
                        }
                    }
                }

                Thread.sleep(1000); 
            }
        } catch (InterruptedException ex) {

        }
    }
}
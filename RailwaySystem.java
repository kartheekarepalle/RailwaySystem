import java.util.*;

class Passenger {
    static int idCounter = 1;
    int id;
    String name;
    String coachType;
    String status; // Confirmed / Waiting

    public Passenger(String name, String coachType, String status) {
        this.id = idCounter++;
        this.name = name;
        this.coachType = coachType;
        this.status = status;
    }
}

class Coach {
    String coachName;
    int capacity = 60;
    int waitingLimit = 10;

    List<Passenger> confirmedList = new ArrayList<>();
    Queue<Passenger> waitingList = new LinkedList<>();

    public Coach(String name) {
        this.coachName = name;
    }

    public void bookTicket(String name) {
        if (confirmedList.size() < capacity) {
            Passenger p = new Passenger(name, coachName, "Confirmed");
            confirmedList.add(p);
            System.out.println("Booking Confirmed! ID: " + p.id);
        } else if (waitingList.size() < waitingLimit) {
            Passenger p = new Passenger(name, coachName, "Waiting");
            waitingList.add(p);
            System.out.println("Added to Waiting List. ID: " + p.id);
        } else {
            System.out.println("No seats available (including waiting list).");
        }
    }

    public void cancelTicket(int id) {
        Iterator<Passenger> it = confirmedList.iterator();
        while (it.hasNext()) {
            Passenger p = it.next();
            if (p.id == id) {
                it.remove();
                System.out.println("Ticket Cancelled for ID: " + id);

                // Move waiting to confirmed
                if (!waitingList.isEmpty()) {
                    Passenger wp = waitingList.poll();
                    wp.status = "Confirmed";
                    confirmedList.add(wp);
                    System.out.println("Waiting passenger ID " + wp.id + " moved to Confirmed.");
                }
                return;
            }
        }

        // Check waiting list
        Iterator<Passenger> wit = waitingList.iterator();
        while (wit.hasNext()) {
            Passenger p = wit.next();
            if (p.id == id) {
                wit.remove();
                System.out.println("Waiting Ticket Cancelled for ID: " + id);
                return;
            }
        }

        System.out.println("Passenger ID not found.");
    }

    public void showAvailability() {
        System.out.println("\n--- " + coachName + " ---");
        System.out.println("Confirmed Seats: " + confirmedList.size() + "/" + capacity);
        System.out.println("Waiting List: " + waitingList.size() + "/" + waitingLimit);
    }

    public void prepareChart() {
        System.out.println("\n--- Chart for " + coachName + " ---");
        for (Passenger p : confirmedList) {
            System.out.println("ID: " + p.id + " Name: " + p.name + " Status: " + p.status);
        }
    }
}

public class RailwaySystem {
    static Scanner sc = new Scanner(System.in);

    static Coach ac = new Coach("AC Coach");
    static Coach nonAc = new Coach("Non-AC Coach");
    static Coach seater = new Coach("Seater");

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Railway Reservation System =====");
            System.out.println("1. Book Ticket");
            System.out.println("2. Check Availability");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Prepare Chart");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    book();
                    break;
                case 2:
                    availability();
                    break;
                case 3:
                    cancel();
                    break;
                case 4:
                    chart();
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    static Coach chooseCoach() {
        System.out.println("Select Coach: 1.AC 2.Non-AC 3.Seater");
        int ch = sc.nextInt();
        switch (ch) {
            case 1:
                return ac;
            case 2:
                return nonAc;
            case 3:
                return seater;
            default:
                System.out.println("Invalid coach");
                return null;
        }
    }

    static void book() {
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        Coach coach = chooseCoach();
        if (coach != null) {
            coach.bookTicket(name);
        }
    }

    static void availability() {
        ac.showAvailability();
        nonAc.showAvailability();
        seater.showAvailability();
    }

    static void cancel() {
        System.out.print("Enter Passenger ID: ");
        int id = sc.nextInt();

        ac.cancelTicket(id);
        nonAc.cancelTicket(id);
        seater.cancelTicket(id);
    }

    static void chart() {
        ac.prepareChart();
        nonAc.prepareChart();
        seater.prepareChart();
    }
}
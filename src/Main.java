import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EventQueue eventQueue = new EventQueue();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nEvent Management System");
            System.out.println("1. View Queued Events");
            System.out.println("2. Add New Event");
            System.out.println("3. View Processed Events");
            System.out.println("4. Process Next Event");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            while (!scanner.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.println("Queued Events: " + eventQueue.getQueuedEvents());
                    break;
                case 2:
                    System.out.print("Enter event name: ");
                    String eventName = scanner.nextLine();
                    System.out.print("Enter processing time (ms): ");
                    int timeMs = 0;
                    while (true) {
                        try {
                            timeMs = Integer.parseInt(scanner.nextLine());
                            if (timeMs > 0) break;
                            System.out.print("Please enter a positive number: ");
                        } catch (NumberFormatException e) {
                            System.out.print("Please enter a valid number: ");
                        }
                    }
                    Event event = new Event(eventName, timeMs);
                    boolean added = eventQueue.enqueue(event);
                    if (added) {
                        System.out.println("Event added: " + event);
                    } else {
                        System.out.println("Event already exists!");
                    }
                    break;
                case 3:
                    System.out.println("Processed Events: " + eventQueue.getProcessedEvents());
                    break;
                case 4:
                    Event processedEvent = eventQueue.dequeue();
                    if (processedEvent != null) {
                        System.out.println("Processed Event: " + processedEvent);
                    } else {
                        System.out.println("No events to process.");
                    }
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);

        scanner.close();
    }
}
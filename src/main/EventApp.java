package main;

import dto.Event;
import service.EventService;

import java.sql.Date;
import java.util.Scanner;

public class EventApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EventService service = new EventService();

        while (true) {

            System.out.println("\n===== Event Management =====");
            System.out.println("1. Create Event");
            System.out.println("2. View Events");
            System.out.println("3. Delete Event");
            System.out.println("4. Register Participant");
            System.out.println("5. Mark Attendance");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Event Name: ");
                    String name = sc.nextLine();
                    System.out.print("Event Date (YYYY-MM-DD): ");
                    Date date = Date.valueOf(sc.nextLine());
                    System.out.print("Venue: ");
                    String venue = sc.nextLine();
                    service.createEvent(new Event(name, date, venue));
                    break;

                case 2:
                    service.viewEvents();
                    break;

                case 3:
                    System.out.print("Enter Event ID: ");
                    service.deleteEvent(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Event ID: ");
                    int eid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Participant Name: ");
                    String pname = sc.nextLine();
                    service.register(eid, pname);
                    break;

                case 5:
                    System.out.print("Enter Registration ID: ");
                    service.markAttendance(sc.nextInt());
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}

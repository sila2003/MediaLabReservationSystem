import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        List<Student> students = createStudents();
        List<Equipment> equipmentList = createEquipment();

        DiscountPolicy discountPolicy = new LoyaltyDiscountPolicy();

        ReservationService reservationService =
                new ReservationService(students, equipmentList, discountPolicy);

        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {

            printMenu();

            System.out.print("Choice: ");
            int choice = readInt(scanner);

            switch (choice) {

                case 1:
                    reservationService.printStudents();
                    break;

                case 2:
                    reservationService.printEquipment();
                    break;

                case 3:
                    createReservation(scanner, reservationService);
                    break;

                case 4:
                    returnEquipment(scanner, reservationService);
                    break;

                case 5:
                    reservationService.printActiveReservations();
                    break;

                case 6:
                    reservationService.printReport();
                    break;

                case 0:
                    running = false;
                    System.out.println("Program finished.");
                    break;

                default:
                    System.out.println("Error: unknown option.");
            }

            System.out.println();
        }

        scanner.close();
    }

    private static List<Student> createStudents() {

        List<Student> students = new ArrayList<>();

        students.add(new Student("S001", "Anna Kowalska", "12c", 120));
        students.add(new Student("S002", "Marek Nowak", "12c", 40));
        students.add(new Student("S003", "Julia Zielinska", "13a", 0));

        return students;
    }

    private static List<Equipment> createEquipment() {

        List<Equipment> equipmentList = new ArrayList<>();

        equipmentList.add(new LaptopSet(
                "E001",
                "Lenovo ThinkPad Lab",
                80,
                32,
                true
        ));

        equipmentList.add(new LaptopSet(
                "E002",
                "Dell XPS Demo",
                100,
                16,
                false
        ));

        equipmentList.add(new CameraKit(
                "E003",
                "Sony Content Kit",
                90,
                3,
                true
        ));

        equipmentList.add(new CameraKit(
                "E004",
                "Canon Interview Kit",
                70,
                1,
                true
        ));

        return equipmentList;
    }

    private static void printMenu() {

        System.out.println("1. Display students");
        System.out.println("2. Display equipment");
        System.out.println("3. Create reservation");
        System.out.println("4. Return equipment");
        System.out.println("5. Display active reservations");
        System.out.println("6. Display report");
        System.out.println("0. Exit");
    }

    private static void createReservation(Scanner scanner,
                                          ReservationService reservationService) {

        System.out.print("Enter student id: ");
        String studentId = scanner.nextLine();

        System.out.print("Enter equipment id: ");
        String equipmentId = scanner.nextLine();

        System.out.print("Enter number of days: ");
        int days = readInt(scanner);

        reservationService.createReservation(studentId, equipmentId, days);
    }

    private static void returnEquipment(Scanner scanner,
                                        ReservationService reservationService) {

        System.out.print("Enter reservation id: ");
        String reservationId = scanner.nextLine();

        reservationService.returnEquipment(reservationId);
    }

    private static int readInt(Scanner scanner) {

        while (!scanner.hasNextInt()) {
            System.out.println("Error: please enter a number.");
            scanner.nextLine();
            System.out.print("Try again: ");
        }

        int number = scanner.nextInt();
        scanner.nextLine();

        return number;
    }
}
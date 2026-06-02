import java.util.ArrayList;
import java.util.List;

public class ReservationService {

    private List<Student> students;
    private List<Equipment> equipmentList;
    private List<Reservation> reservations;
    private DiscountPolicy discountPolicy;
    private int nextReservationNumber;

    public ReservationService(List<Student> students,
                              List<Equipment> equipmentList,
                              DiscountPolicy discountPolicy) {

        this.students = students;
        this.equipmentList = equipmentList;
        this.discountPolicy = discountPolicy;
        this.reservations = new ArrayList<>();
        this.nextReservationNumber = 1;
    }

    public Reservation createReservation(String studentId,
                                         String equipmentId,
                                         int days) {

        Student student = findStudentById(studentId);
        if (student == null) {
            System.out.println("Error: student " + studentId + " does not exist.");
            return null;
        }

        Equipment equipment = findEquipmentById(equipmentId);
        if (equipment == null) {
            System.out.println("Error: equipment " + equipmentId + " does not exist.");
            return null;
        }

        if (!equipment.isAvailable()) {
            System.out.println("Error: equipment " + equipmentId + " is not available.");
            return null;
        }

        if (days < 1 || days > 14) {
            System.out.println("Error: number of days must be between 1 and 14.");
            return null;
        }

        String reservationId = String.format("R%03d", nextReservationNumber);
        nextReservationNumber++;

        Reservation reservation = new Reservation(
                reservationId,
                student,
                equipment,
                days
        );

        equipment.setAvailable(false);
        reservations.add(reservation);

        System.out.println("Reservation " + reservationId + " created.");
        System.out.println("Equipment: " + equipment.getName());
        System.out.printf("Cost: %.2f PLN%n",
                reservation.calculateTotalCost(discountPolicy));
        System.out.println("Status: " + reservation.getStatus());

        return reservation;
    }

    public void returnEquipment(String reservationId) {

        Reservation reservation = findReservationById(reservationId);

        if (reservation == null) {
            System.out.println("Error: reservation " + reservationId + " does not exist.");
            return;
        }

        if (reservation.getStatus() != ReservationStatus.ACTIVE) {
            System.out.println("Error: reservation " + reservationId + " is not active.");
            return;
        }

        reservation.setStatus(ReservationStatus.RETURNED);
        reservation.getEquipment().setAvailable(true);

        double cost = reservation.calculateTotalCost(discountPolicy);
        int points = (int) (cost / 10);

        reservation.getStudent().addLoyaltyPoints(points);

        System.out.println("Equipment returned.");
        System.out.println("The student received " + points + " loyalty points.");
    }

    public void printStudents() {

        System.out.println("Students:");

        for (Student student : students) {
            System.out.println(student);
        }
    }

    public void printEquipment() {

        System.out.println("Equipment:");

        for (Equipment equipment : equipmentList) {
            System.out.println(equipment.getDisplayText());
        }
    }

    public void printActiveReservations() {

        System.out.println("Active reservations:");

        boolean found = false;

        for (Reservation reservation : reservations) {
            if (reservation.getStatus() == ReservationStatus.ACTIVE) {
                System.out.println(reservation.getDisplayText());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No active reservations.");
        }
    }

    public void printReport() {

        System.out.println("Completed reservations:");

        double totalRevenue = 0;
        boolean found = false;

        for (Reservation reservation : reservations) {
            if (reservation.getStatus() == ReservationStatus.RETURNED) {
                double cost = reservation.calculateTotalCost(discountPolicy);
                totalRevenue += cost;

                System.out.println(reservation.getDisplayText()
                        + " | Cost: "
                        + String.format("%.2f PLN", cost));

                found = true;
            }
        }

        if (!found) {
            System.out.println("No completed reservations.");
        }

        System.out.printf("Total revenue: %.2f PLN%n", totalRevenue);

        Student bestStudent = findStudentWithHighestLoyaltyPoints();

        if (bestStudent != null) {
            System.out.println("Student with highest loyalty points: "
                    + bestStudent.getFullName()
                    + " - "
                    + bestStudent.getLoyaltyPoints()
                    + " points");
        }
    }

    private Student findStudentById(String studentId) {

        for (Student student : students) {
            if (student.getId().equalsIgnoreCase(studentId)) {
                return student;
            }
        }

        return null;
    }

    private Equipment findEquipmentById(String equipmentId) {

        for (Equipment equipment : equipmentList) {
            if (equipment.getId().equalsIgnoreCase(equipmentId)) {
                return equipment;
            }
        }

        return null;
    }

    private Reservation findReservationById(String reservationId) {

        for (Reservation reservation : reservations) {
            if (reservation.getId().equalsIgnoreCase(reservationId)) {
                return reservation;
            }
        }

        return null;
    }

    private Student findStudentWithHighestLoyaltyPoints() {

        if (students.isEmpty()) {
            return null;
        }

        Student bestStudent = students.get(0);

        for (Student student : students) {
            if (student.getLoyaltyPoints() > bestStudent.getLoyaltyPoints()) {
                bestStudent = student;
            }
        }

        return bestStudent;
    }
}
import java.util.ArrayList;
import java.util.List;

public class ReservationService {

    private List<Student> students;
    private List<Equipment> equipmentList;
    private List<Reservation> reservations;

    private DiscountPolicy discountPolicy;

    public ReservationService(DiscountPolicy discountPolicy) {
        this.discountPolicy = discountPolicy;

        students = new ArrayList<>();
        equipmentList = new ArrayList<>();
        reservations = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void addEquipment(Equipment equipment) {
        equipmentList.add(equipment);
    }

    public List<Student> getStudents() {
        return students;
    }

    public List<Equipment> getEquipmentList() {
        return equipmentList;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public Student findStudentById(String id) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                return student;
            }
        }
        return null;
    }

    public Equipment findEquipmentById(String id) {
        for (Equipment equipment : equipmentList) {
            if (equipment.getId().equals(id)) {
                return equipment;
            }
        }
        return null;
    }

    public Reservation createReservation(String studentId,
                                         String equipmentId,
                                         int days) {

        Student student = findStudentById(studentId);

        if (student == null) {
            System.out.println("Student not found.");
            return null;
        }

        Equipment equipment = findEquipmentById(equipmentId);

        if (equipment == null) {
            System.out.println("Equipment not found.");
            return null;
        }

        if (!equipment.isAvailable()) {
            System.out.println("Equipment is not available.");
            return null;
        }

        if (days < 1 || days > 14) {
            System.out.println("Days must be between 1 and 14.");
            return null;
        }

        String reservationId = "R00" + (reservations.size() + 1);

        Reservation reservation =
                new Reservation(
                        reservationId,
                        student,
                        equipment,
                        days
                );

        reservations.add(reservation);

        equipment.setAvailable(false);

        double cost =
                reservation.calculateTotalCost(discountPolicy);

        System.out.println("Reservation created.");
        System.out.println("Cost: " + cost + " PLN");

        return reservation;
    }

    public void returnEquipment(String reservationId) {

        Reservation reservation = null;

        for (Reservation r : reservations) {

            if (r.getId().equals(reservationId)) {
                reservation = r;
                break;
            }
        }

        if (reservation == null) {
            System.out.println("Reservation not found.");
            return;
        }

        if (reservation.getStatus() != ReservationStatus.ACTIVE) {
            System.out.println("Reservation is not active.");
            return;
        }

        reservation.setStatus(ReservationStatus.RETURNED);

        reservation.getEquipment().setAvailable(true);

        double cost =
                reservation.calculateTotalCost(discountPolicy);

        int points = (int) (cost / 10);

        reservation.getStudent().addLoyaltyPoints(points);

        System.out.println("Equipment returned.");
        System.out.println("Student received "
                + points
                + " loyalty points.");
    }
}
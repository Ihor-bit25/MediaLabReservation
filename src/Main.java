import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ReservationService service =
                new ReservationService(
                        new LoyaltyDiscountPolicy()
                );

        service.addStudent(
                new Student(
                        "S001",
                        "Anna Kowalska",
                        "12c",
                        120
                )
        );

        service.addStudent(
                new Student(
                        "S002",
                        "Marek Nowak",
                        "12c",
                        40
                )
        );

        service.addStudent(
                new Student(
                        "S003",
                        "Julia Zielinska",
                        "13a",
                        0
                )
        );

        service.addEquipment(
                new LaptopSet(
                        "E001",
                        "Lenovo ThinkPad Lab",
                        80,
                        32,
                        true
                )
        );

        service.addEquipment(
                new LaptopSet(
                        "E002",
                        "Dell XPS Demo",
                        100,
                        16,
                        false
                )
        );

        service.addEquipment(
                new CameraKit(
                        "E003",
                        "Sony Content Kit",
                        90,
                        3,
                        true
                )
        );

        service.addEquipment(
                new CameraKit(
                        "E004",
                        "Canon Interview Kit",
                        70,
                        1,
                        true
                )
        );

        int choice;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Show students");
            System.out.println("2. Show equipment");
            System.out.println("3. Create reservation");
            System.out.println("4. Return equipment");
            System.out.println("5. Show active reservations");
            System.out.println("0. Exit");

            System.out.print("Choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    for (Student student : service.getStudents()) {

                        System.out.println(
                                student.getId()
                                        + " | "
                                        + student.getFullName()
                                        + " | "
                                        + student.getGroupName()
                                        + " | Points: "
                                        + student.getLoyaltyPoints()
                        );
                    }

                    break;

                case 2:

                    for (Equipment equipment :
                            service.getEquipmentList()) {

                        System.out.println(
                                equipment.getDisplayText()
                        );
                    }

                    break;

                case 3:

                    System.out.print(
                            "Student ID: "
                    );
                    String studentId =
                            scanner.nextLine();

                    System.out.print(
                            "Equipment ID: "
                    );
                    String equipmentId =
                            scanner.nextLine();

                    System.out.print(
                            "Days: "
                    );
                    int days =
                            scanner.nextInt();
                    scanner.nextLine();

                    service.createReservation(
                            studentId,
                            equipmentId,
                            days
                    );

                    break;

                case 4:

                    System.out.print(
                            "Reservation ID: "
                    );

                    String reservationId =
                            scanner.nextLine();

                    service.returnEquipment(
                            reservationId
                    );

                    break;

                case 5:

                    for (Reservation reservation :
                            service.getReservations()) {

                        if (reservation.getStatus()
                                == ReservationStatus.ACTIVE) {

                            System.out.println(
                                    reservation.getDisplayText()
                            );
                        }
                    }

                    break;

                case 0:

                    System.out.println(
                            "Program ended."
                    );

                    break;

                default:

                    System.out.println(
                            "Wrong option."
                    );
            }

        } while (choice != 0);

        scanner.close();
    }
}
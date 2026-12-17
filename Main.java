package Assignment1;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        LockerRoom room = new LockerRoom(n);

        for (int i = 0; i < n; i++) {
            int size = sc.nextInt();
            room.addLocker(size);
        }

        room.status();

        while (true) {
            String command = sc.next();

            if (command.equals("put")) {
                String name = sc.next();
                int size = sc.nextInt();

                try {
                    Student student = new Student(name, size);
                    room.put(student);
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }

            } else if (command.equals("take")) {
                String name = sc.next();
                room.take(name);

            } else if (command.equals("where")) {
                String name = sc.next();
                room.where(name);

            } else if (command.equals("status")) {
                room.status();

            } else if (command.equals("report")) {
                room.report();

            } else if (command.equals("exit")) {
                break;

            } else {
                System.out.println("Error");
            }
        }

        sc.close();
    }
}

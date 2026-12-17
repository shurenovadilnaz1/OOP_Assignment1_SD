package Assignment1;


public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Invalid capacity");
        }

        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (size < 1 || size > 100) {
            System.out.println("Error: a locker size must be from 1 to 100 l");
            return;
        }

        if (count == lockers.length) {
            System.out.println("Error: lockers is full");
            return;
        }

        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public Locker findLocker(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                if (lockers[i].getOwner().getName().equals(name)) {
                    return lockers[i];
                }
            }
        }

        return null;
    }

    public void put(Student student) {
        if (student == null) {
            System.out.println("Error: enter student name");
            return;
        }

        if (findLocker(student.getName()) != null) {
            System.out.println("Error: " + student.getName()
                    + " already has a locker");
            return;
        }

        Locker best = null;

        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree()) {
                if (lockers[i].getSize() >= student.getBagSize()) {
                    if (best == null) {
                        best = lockers[i];
                    } else if (lockers[i].getSize() < best.getSize()) {
                        best = lockers[i];
                    }
                }
            }
        }

        if (best == null) {
            System.out.println("Error: no free locker for "
                    + student.getName());
        } else {
            best.put(student);

            System.out.println(student.getName()
                    + " -> locker " + best.getNumber()
                    + " (" + best.getSize() + " l)");
        }
    }

    public void take(String name) {
        Locker locker = findLocker(name);

        if (locker == null) {
            System.out.println("Error: " + name + " has no locker");
        } else {
            locker.take();

            System.out.println(name + " took the bag from locker "
                    + locker.getNumber());
        }
    }

    public void where(String name) {
        Locker locker = findLocker(name);

        if (locker == null) {
            System.out.println("Error: " + name + " has no locker");
        } else {
            System.out.println(name + ": locker " + locker.getNumber());
        }
    }

    public void status() {
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];

            System.out.print("Locker " + l.getNumber()
                    + " (" + l.getSize() + " l): ");

            if (l.isFree()) {
                System.out.println("free");
            } else {
                System.out.println(l.getOwner().getName()
                        + ", bag " + l.getOwner().getBagSize() + " l");
            }
        }
    }

    public void report() {
        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bags = 0;
        int empty = 0;

        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];

            System.out.print("Locker " + l.getNumber()
                    + " (" + l.getSize() + " l): ");

            if (l.isFree()) {
                freeVolume += l.getSize();
                System.out.println("free");
            } else {
                occupied++;
                occupiedVolume += l.getSize();
                bags += l.getOwner().getBagSize();
                empty += l.getEmptySpace();

                System.out.println(l.getOwner().getName()
                        + ", bag " + l.getOwner().getBagSize()
                        + " l, empty " + l.getEmptySpace() + " l");
            }
        }

        System.out.println("Occupied lockers: " + occupied + " of " + count);
        System.out.println("Free volume: " + freeVolume + " l");
        System.out.println("Occupied volume: " + occupiedVolume
                + " l (bags " + bags + " l, empty " + empty + " l)");
    }
}

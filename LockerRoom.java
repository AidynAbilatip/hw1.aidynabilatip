public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Error: capacity must be at least 1");
        }
        this.lockers = new Locker[capacity];
        this.count = 0;
    }

    public String addLocker(int size) {
        if (count >= lockers.length) {
            return "Error: locker room is full";
        }
        try {
            lockers[count] = new Locker(count + 1, size);
            count++;
            return null; // сәтті қосылды
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }
    }

    private Locker findLockerByName(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equalsIgnoreCase(name)) {
                return lockers[i];
            }
        }
        return null;
    }

    public String put(Student student) {
        if (student == null) {
            return "Error: invalid student";
        }
        if (findLockerByName(student.getName()) != null) {
            return "Error: " + student.getName() + " already has a locker";
        }

        Locker bestLocker = null;
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (current.isFree() && current.getSize() >= student.getBagSize()) {
                if (bestLocker == null
                        || current.getSize() < bestLocker.getSize()
                        || (current.getSize() == bestLocker.getSize() && current.getNumber() < bestLocker.getNumber())) {
                    bestLocker = current;
                }
            }
        }

        if (bestLocker == null) {
            return "Error: no free locker for " + student.getName();
        }

        bestLocker.put(student);
        return student.getName() + " -> locker " + bestLocker.getNumber() + " (" + bestLocker.getSize() + " l)";
    }

    public String take(String name) {
        Locker locker = findLockerByName(name);
        if (locker == null) {
            return "Error: " + name + " has no locker";
        }
        int num = locker.getNumber();
        locker.take();
        return name + " took the bag from locker " + num;
    }

    public String where(String name) {
        Locker locker = findLockerByName(name);
        if (locker == null) {
            return "Error: " + name + " has no locker";
        }
        return name + ": locker " + locker.getNumber();
    }

    public void printStatus() {
        for (int i = 0; i < count; i++) {
            System.out.println(lockers[i].toStatusString());
        }
    }

    public void printReport() {
        int occupiedCount = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int totalBagsVolume = 0;
        int totalEmptyInOccupied = 0;

        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            System.out.println(l.toReportString());
            if (l.isFree()) {
                freeVolume += l.getSize();
            } else {
                occupiedCount++;
                occupiedVolume += l.getSize();
                totalBagsVolume += l.getOwner().getBagSize();
                totalEmptyInOccupied += l.getEmptySpace();
            }
        }

        System.out.println("Occupied lockers: " + occupiedCount + " of " + count);
        System.out.println("Free volume: " + freeVolume + " l");
        System.out.println("Occupied volume: " + occupiedVolume + " l (bags " + totalBagsVolume + " l, empty " + totalEmptyInOccupied + " l)");
    }
}
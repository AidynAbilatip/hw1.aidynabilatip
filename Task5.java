public class Task5 {
    public static void main(String[] args) {
        LockerRoom room = new LockerRoom(6);
        int[] sizes = {10, 20, 20, 30, 50, 80};
        for (int s : sizes) room.addLocker(s);

        LockerRoom emptyRoom = new LockerRoom(1);
        check("1. addLocker(0)", "Error: a locker size must be 1-100", emptyRoom.addLocker(0));
        check("2. put Aliya 20", "Aliya -> locker 2 (20 l)", room.put(new Student("Aliya", 20)));
        check("3. put Dias 20", "Dias -> locker 3 (20 l)", room.put(new Student("Dias", 20)));
        check("4. put Timur 90", "Error: no free locker for Timur", room.put(new Student("Timur", 90)));
        check("5. put Aliya 5", "Error: Aliya already has a locker", room.put(new Student("Aliya", 5)));

        String bagErr = "";
        try {
            new Student("Erlan", 120);
        } catch (IllegalArgumentException e) {
            bagErr = e.getMessage();
        }
        check("6. put Erlan 120", "Error: a bag must have 1-100 l", bagErr);

        check("7. where Aliya", "Aliya: locker 2", room.where("Aliya"));
        check("8. take Bob", "Error: Bob has no locker", room.take("Bob"));
    }

    private static void check(String name, String expected, String actual) {
        String status = expected.equals(actual) ? "PASS" : "FAIL";
        System.out.println(name + " | Expected: " + expected + " | Actual: " + actual + " | " + status);
    }
}
public class Task2 {
    public static void main(String[] args) {
        LockerRoom room = new LockerRoom(6);
        int[] sizes = {10, 20, 20, 30, 50, 80};
        for (int s : sizes) room.addLocker(s);

        System.out.println(room.put(new Student("Aliya", 15)));
        System.out.println(room.put(new Student("Dias", 25)));
        System.out.println(room.put(new Student("Timur", 90)));
        System.out.println(room.put(new Student("Aliya", 5)));

        try {
            System.out.println(room.put(new Student("Erlan", 120)));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(room.take("Aliya"));
        System.out.println(room.take("Bob"));
        room.printStatus();
    }
}

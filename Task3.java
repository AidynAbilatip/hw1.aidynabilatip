public class Task3 {
    public static void main(String[] args) {
        LockerRoom room = new LockerRoom(6);
        int[] sizes = {10, 20, 20, 30, 50, 80};
        for (int s : sizes) room.addLocker(s);

        System.out.println(room.put(new Student("Aliya", 15)));
        System.out.println(room.put(new Student("Dias", 25)));
        System.out.println(room.put(new Student("Erlan", 18)));
        System.out.println(room.where("Dias"));
        System.out.println(room.where("Bob"));
        room.printReport();
    }
}

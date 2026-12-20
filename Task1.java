public class Task1 {
    public static void main(String[] args) {
        LockerRoom room = new LockerRoom(6);
        int[] sizes = {10, 20, 20, 30, 50, 80};

        for (int s : sizes) {
            String err = room.addLocker(s);
            if (err != null) {
                System.out.println(err);
            }
        }
        room.printStatus();

        System.out.println("\n--- Testing invalid size ---");
        LockerRoom testRoom = new LockerRoom(3);
        int[] badSizes = {30, 0, 10};
        for (int s : badSizes) {
            String err = testRoom.addLocker(s);
            if (err != null) {
                System.out.println(err);
            }
        }
    }
}
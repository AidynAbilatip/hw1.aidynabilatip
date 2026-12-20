public class Task4 {
    public static void main(String[] args) {
        String barcode = "262569";

        LockerRoom room = new LockerRoom(6);
        int[] sizes = {10, 20, 20, 30, 50, 80};
        for (int s : sizes) room.addLocker(s);


        for (int i = 0; i < 6; i++) {
            int digit = barcode.charAt(i) - '0';
            int bagSize = (digit + 1) * 5;
            System.out.println(room.put(new Student("S" + (i + 1), bagSize)));
        }


        System.out.println(room.take("S2"));
        System.out.println(room.take("S5"));


        System.out.println(room.put(new Student("S7", 40)));
        System.out.println(room.put(new Student("S8", 15)));


        room.printReport();
    }
}
import java.util.Scanner;

public class Main {
    private static final int[] TASK1_SIZES = {10, 20, 20, 30, 50, 80};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("TASK 1");
        runTask1Demo();

        System.out.println("\n=== TASK 4");
        runTask4("262501");

        System.out.println("\n=== TASK 5 TESTS ===");
        runTask5Tests();

        System.out.println("\n=== INTERACTIVE MODE ");
        LockerRoom room = createTask1Room();
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            if (line.equalsIgnoreCase("exit")) {
                break;
            }
            System.out.println(handleCommand(room, line));
        }
        scanner.close();
    }

    private static LockerRoom createTask1Room() {
        LockerRoom room = new LockerRoom(TASK1_SIZES.length);
        for (int size : TASK1_SIZES) {
            room.addLocker(size);
        }
        return room;
    }

    private static void runTask1Demo() {
        LockerRoom room = createTask1Room();
        System.out.println(room.status());

        LockerRoom invalidRoom = new LockerRoom(3);
        int[] testSizes = {30, 0, 10};
        for (int size : testSizes) {
            String res = invalidRoom.addLocker(size);
            if (res.startsWith("Error:")) {
                System.out.println(res);
            }
        }
    }

    private static String handleCommand(LockerRoom room, String line) {
        String[] parts = line.split("\\s+");
        String cmd = parts[0];

        if (cmd.equals("put")) {
            if (parts.length != 3) {
                return "Error: usage: put <name> <size>";
            }
            int size;
            try {
                size = Integer.parseInt(parts[2]);
            } catch (NumberFormatException e) {
                return "Error: a bag must have 1-100 liters";
            }
            if (size < 1 || size > 100) {
                return "Error: a bag must have 1-100 liters";
            }
            Student student = new Student(parts[1], size);
            return room.put(student);
        }
        if (cmd.equals("take")) {
            if (parts.length != 2) {
                return "Error: usage: take <name>";
            }
            return room.take(parts[1]);
        }
        if (cmd.equals("where")) {
            if (parts.length != 2) {
                return "Error: usage: where <name>";
            }
            return room.where(parts[1]);
        }
        if (cmd.equals("status")) {
            return room.status();
        }
        if (cmd.equals("report")) {
            return room.report();
        }
        return "Error: unknown command";
    }

    private static void runTask4(String barcode) {
        if (barcode == null || barcode.length() != 6) {
            System.out.println("Error: barcode must have 6 digits");
            return;
        }
        int[] bags = new int[6];
        for (int i = 0; i < 6; i++) {
            char ch = barcode.charAt(i);
            if (!Character.isDigit(ch)) {
                System.out.println("Error: barcode must contain only digits");
                return;
            }
            int d = ch - '0';
            bags[i] = (d + 1) * 5;
        }

        LockerRoom room = createTask1Room();
        for (int i = 0; i < 6; i++) {
            System.out.println(room.put(new Student("S" + (i + 1), bags[i])));
        }
        System.out.println(room.take("S2"));
        System.out.println(room.take("S5"));
        System.out.println(room.put(new Student("S7", 40)));
        System.out.println(room.put(new Student("S8", 15)));
        System.out.println(room.report());
    }

    private static void runTask5Tests() {
        LockerRoom room = createTask1Room();
        System.out.println("1. " + handleCommand(room, "put Aliya 20"));      // exact fit -> locker 2 (20L)
        System.out.println("2. " + handleCommand(room, "put Erlan 120"));     // invalid bag size
        System.out.println("3. " + handleCommand(room, "put Dias 30"));      // locker 4 (30L)
        System.out.println("4. " + handleCommand(room, "take Bob"));        // no locker
        System.out.println("5. " + handleCommand(room, "put Aliya 5"));       // duplicate student
        System.out.println("6. " + handleCommand(room, "put Timur 90"));     // no fit
        System.out.println("7. " + handleCommand(room, "put Maya abc"));    // non-numeric input
        System.out.println("8. " + handleCommand(room, "take Aliya"));      // normal take
    }
}
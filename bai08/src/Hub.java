import java.util.Scanner;
public class Hub {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your input : ");
        int n = Integer.parseInt(scanner.nextLine());
        System.out.println("Turn Off All Devices: ");
        for (int x = 0 ; x < n ; x++ ) {
            String line = scanner.nextLine();
            String[] parts = line.split(" ");
            String type = parts[0];
            int id = Integer.parseInt(parts[1]);
            String name = parts[2];
            if (type.equals("L")) {
                LivingRoomLight L = new LivingRoomLight(type, id, name);
                L.TurnIt();
            } else if (type.equals("AC")) {
                BedRoomAC B = new BedRoomAC(type, id, name);
                B.TurnIt();
            } else if (type.equals("S")) {
                SmartSpeaker S = new SmartSpeaker(type, id, name);
                S.TurnIt();
            } else if (type.equals("C")) {
                WindowCurtain C = new WindowCurtain(type, id, name);
                C.TurnIt();
            }
        }
    }
}

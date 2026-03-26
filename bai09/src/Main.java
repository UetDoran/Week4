import java.util.*;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your input");
        int n = Integer.parseInt(scanner.nextLine());
        WareHouse<Foods> foodsWareHouse = new WareHouse<>();
        WareHouse<Electronics> electronicsWareHouse = new WareHouse<>();
        for (int x = 0;x<n ;x++){
            int check = n - 1 - x;
            String line = scanner.nextLine();
            String[] parts = line.split(" ");
            if(parts[0].equals("F")){
                String id = parts[1];
                String name = parts[2];
                String date = parts[3];
                foodsWareHouse.add(new Foods(id,name,date));
            }
            else if(parts[0].equals("E")){
                String id = parts[1];
                String name = parts[2];
                int warrentymonth = Integer.parseInt(parts[3]);
                electronicsWareHouse.add(new Electronics(id,name,warrentymonth));
            }
        }
        System.out.println("Kho Thuc pham");
        foodsWareHouse.CheckWare();
        System.out.println("Kho Dien tu");
        electronicsWareHouse.CheckWare();
    }
}

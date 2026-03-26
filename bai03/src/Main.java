import java.util.*;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your input");
        int n = Integer.parseInt(scanner.nextLine());
        double count = 0;
        for (int x = 0;x < n;x++){
            String line = scanner.nextLine();
            String[] parts = line.split(" ");
            if(parts[0].equals("O")){
                String id = parts[1];
                String name = parts[2];
                double salary = Double.parseDouble(parts[3]);
                OfficeWorker o = new OfficeWorker(salary);
                System.out.println(name+" - Pay: "+o.calculatePay());
                o.work();
                count += o.calculatePay();
            }
            else {
                String id = parts[1];
                String name = parts[2];
                double salary = Double.parseDouble(parts[3]);
                double overtime = Double.parseDouble(parts[4]);
                Technician t = new Technician(salary,overtime);
                System.out.println(name+" - Pay: "+t.calculatePay());
                t.work();
                count += t.calculatePay();
            }
        }
        System.out.println("Total Pay = "+count);
    }
}

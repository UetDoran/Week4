import java.util.*;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your input:");
        int n = Integer.parseInt(scanner.nextLine());
        LibrarySelections<Book> B = new LibrarySelections<>();
        LibrarySelections<DVD> D = new LibrarySelections<>();
        for(int x = 0;x < n ;x++){
            String line = scanner.nextLine();
            String[] parts = line.split(" ");

            if(parts[0].equals("B")){
                String id = parts[1];
                String name = parts[2];
                String owner = parts[3];
                int number = Integer.parseInt(parts[4]);
                B.add(new Book(id,name,owner,number));
            }
            else if(parts[0].equals("D")){
                String id = parts[1];
                String name = parts[2];
                String owner = parts[3];
                int number = Integer.parseInt(parts[4]);
                D.add(new DVD(id,name,owner,number));
            }
        }
        System.out.println("Khu vuc Sach");
        B.getList();
        System.out.println("Khu vuc DVD");
        D.getList();
    }
}

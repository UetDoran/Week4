import java.util.*;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your input");
        int n = Integer.parseInt(scanner.nextLine());
        List<Student> students = new ArrayList<>();
        System.out.println("After removing GPA < 5.0:");
        for(int x= 0 ;x < n;x++){
            String line = scanner.nextLine();
            String[] parts = line.split(" ");
            String id = parts[0];
            String name = parts[1];
            Double gpa = Double.parseDouble(parts[2]);
            students.add(new Student(id,name,gpa));
            if (gpa >= 5.0){System.out.println(id +" "+name+" "+gpa);}
            students.removeIf(student -> student.getGpa() < 5.0);
            students.sort((s1,s2) -> s1.getName().compareTo(s2.getName()));
        }
        System.out.println("After sorting by name:");
        students.forEach(student -> System.out.println(student));
    }
}
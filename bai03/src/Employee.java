abstract class Employee implements IWorkable {
    String id ;
    String name;
    double baseSalary;
    abstract double calculatePay();
}

class OfficeWorker extends Employee {
    public OfficeWorker(double baseSalary){
        this.baseSalary = baseSalary;
    }
    @Override
    public double calculatePay() {return baseSalary;}

    @Override
    public void work() {System.out.println("Soan thao van ban");}
}

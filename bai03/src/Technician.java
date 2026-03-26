class Technician extends Employee  {
    double overtimeHours;
    public Technician(double baseSalary,double overtimeHours){
        this.baseSalary = baseSalary;
        this.overtimeHours = overtimeHours;
    }
    @Override
    double calculatePay() {return baseSalary + overtimeHours *20000;}

    @Override
    public void work() {System.out.println("Lap dat thiet bi");}
}

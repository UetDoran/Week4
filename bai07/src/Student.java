class Student {
    private String id;
    private String name;
    private double gpa;
    public Student(){
    }
    public Student(String id, String name, double gpa){
        this.id=id;
        this.name=name;
        this.gpa = gpa;
    }
    public double getGpa() {return gpa;}
    public String getName() {return name;}
    public String toString(){return id +" "+name+" "+gpa;}
}

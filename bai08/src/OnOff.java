abstract class OnOff {
    private String type;
    private int id;
    private String name;
    public OnOff(String type,int id,String name){
        this.type = type;
        this.id = id;
        this.name = name;
    }
    public void TurnIt(){System.out.println(name+" turned off");}

    public String getName() {return name;}
}

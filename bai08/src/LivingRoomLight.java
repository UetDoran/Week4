class LivingRoomLight extends OnOff implements LightChange {
    public LivingRoomLight(String type,int id,String name){super(type,id,name);}
    public void lightchange() {System.out.println(getName()+" has changed");}
}

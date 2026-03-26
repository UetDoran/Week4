class BedRoomAC extends OnOff implements ConnetWifi {
    public BedRoomAC(String type,int id,String name){super(type,id,name);}
    public void connetwifi() {System.out.println(getName()+" connected to wifi");}
}

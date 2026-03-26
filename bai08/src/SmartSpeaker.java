class SmartSpeaker extends OnOff implements LoudChange,ConnetWifi {
    public SmartSpeaker(String type,int id,String name){super(type,id,name);}
    public void connetwifi() {System.out.println(getName()+" connected to wifi");}
    public void loudchange() {System.out.println(getName()+" has increased the voice");}

}

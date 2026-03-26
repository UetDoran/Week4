
class Foods extends Product {
    private String Date ;
    public Foods(String id,String name,String Date){
        super(id, name);
        this.Date = Date;
    }
    public String PrintList(){return getName()+" - "+Date;}
}

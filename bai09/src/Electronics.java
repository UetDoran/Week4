class Electronics extends Product {
    private int WarrantyMonth;
    public Electronics(String id,String name,int WarrantyMonth){
        super(id, name);
        this.WarrantyMonth = WarrantyMonth;
    }
    public String PrintList(){return getName()+" - "+WarrantyMonth+" thang bao hanh";}
}

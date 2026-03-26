abstract class Product {
    private  String id;
    private String name;
    public Product(String id,String name){
        this.id = id;
        this.name = name;
    }
    abstract String PrintList();
    public String getName() {return name;}
    public String getId() {return id;}
}

class Book extends MediaItem {
    private String author;
    private int pages;
    public Book(String id,String name,String writer,int pages){
        super(id, name);
        this.author = writer;
        this.pages = pages;
    }
    public String showList(){return getName() +" - "+author+" - "+pages;}
}

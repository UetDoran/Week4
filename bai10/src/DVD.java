class DVD extends MediaItem {
    private String director;
    private int durations;
    public DVD(String id,String name,String director,int durations){
        super(id, name);
        this.director = director;
        this.durations = durations;
    }
    public String showList(){return getName() +" - "+director+" - "+durations;}
}
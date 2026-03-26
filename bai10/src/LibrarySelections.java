import java.util.*;
class LibrarySelections<V extends MediaItem> {
    private List<V> Values = new ArrayList<>();
    public void add(V value){Values.add(value); }
    public void remove(V value){Values.remove(value); }
    public void getList(){
        for(V value : Values){System.out.println(value.showList());}
    }
}

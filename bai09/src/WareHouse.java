import java.util.*;
class WareHouse<T extends Product> {
    private List<T> items = new ArrayList<>();
    public void add(T item){
        items.add(item);
    }
    public void remove(T item){
        items.remove(item);
    }
    public void CheckWare(){
        for (T item : items){System.out.println(item.PrintList());}
    }

}

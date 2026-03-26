interface IData {
    void show(); // Mặc định là public abstract
}

class DataManager implements IData {
    // Cố tình KHÔNG ghi public
//    void show() {
//        System.out.println("Show Data");
    //interface de ham show() la public nen ko the ha bac ham show(),bat buoc phai de public

    public void show() {
        System.out.println("Show data");
    }
}
public class Main {
    public static void main(String[] args){
        DataManager d = new DataManager();
        d.show();
    }
}



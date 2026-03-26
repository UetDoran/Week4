public class Main   {
    public static void main(String[] args){
        Pair<String,Integer> p1 = new Pair<>("Tuoi",20);
        System.out.println(p1);
        //Khi gan du lieu kieu String vao Integer,output se bao loi ko phu hop
        Pair<String,String> p2 = new Pair<>("Ma Sv","SV001");
        System.out.println(p2);
        Pair<Integer,Double> p3 = new Pair<>(105,21.5);
        System.out.println(p3);
    }
}


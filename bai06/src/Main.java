import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        Integer[] intArray = {5, 1, 3, 2};
        ArrayUtils.sort(intArray);
        System.out.println(Arrays.toString(intArray));
        String[] strArray = {"Java", "C++", "Python"};
        ArrayUtils.sort(strArray);
        System.out.println(Arrays.toString(strArray));
    }
}
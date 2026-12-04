import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        Arrays.stream(a)
                .filter(n -> n % 2 != 0 )
                .forEach(System.out::println);
    }
}
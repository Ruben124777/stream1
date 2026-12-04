import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Integer> numbers = new ArrayList<>(
                Arrays.asList(1, 2, 3, 4, 5, 7, 5, 9)
        );

        List<Integer> result = new ArrayList<>(numbers);

        numbers.stream()
                .filter(n -> n % 2 != 0)
                .forEach(result::remove);

        System.out.println(result);
    }
}
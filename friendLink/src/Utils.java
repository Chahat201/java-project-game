import java.util.*;

public class Utils {
    public static List<Integer> generateUniqueNumbers(int count) {
        List<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 100; i++) numbers.add(i);
        Collections.shuffle(numbers);
        return numbers.subList(0, count);
    }
}

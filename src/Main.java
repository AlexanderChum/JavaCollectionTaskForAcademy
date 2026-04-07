import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        String[] line = {"Hello", "Hi", "Privet", "World", "Hi"};
        System.out.println(countOfElements(line));

        Integer[] numbers = {1, 2, 3, 4, 5, 1, 0, 1};
        System.out.println(countOfElements(numbers));
    }

    private static <T> Map<T, Integer> countOfElements(T[] array) {
        Map<T, Integer> result = new HashMap<>();

        for (int i = 0; i < array.length; i++) {
            result.put(array[i], result.getOrDefault(array[i], 0) + 1);
        }

        return new HashMap<>(result);
    }
}

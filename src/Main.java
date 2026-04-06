import java.lang.reflect.Array;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String[] words = {"have", "another", "good", "day"};
        Filter<String> toUpperCase = s -> s.toUpperCase();
        System.out.println(Arrays.toString(filter(words, toUpperCase)));

        Integer[] numbers = {1, 2, 3, 4};
        Filter<Integer> squared = n -> n * n;
        System.out.println(Arrays.toString(filter(numbers, squared)));
    }

    private static <T> T[] filter(T[] array, Filter<T> filter) {
        Class<?> componentType = array.getClass().getComponentType();
        T[] result = (T[]) Array.newInstance(componentType, array.length);

        for (int i = 0; i < array.length; i++) {
            result[i] = filter.apply(array[i]);
        }

        return result;
    }
}

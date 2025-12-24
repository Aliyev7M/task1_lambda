import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();

        int[] array = random.ints(10, 1, 101) // 10 numbers from 1 to 100
                .toArray();

        System.out.print("Array elements: ");
        Arrays.stream(array).forEach(n -> System.out.print(n + " "));
        System.out.println();

        int max = Arrays.stream(array).max().getAsInt();

        int min = Arrays.stream(array).min().getAsInt();

        System.out.println("Maximum element: " + max);
        System.out.println("Minimum element: " + min);
    }
}

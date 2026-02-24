import java.util.Arrays;

/**
 * Test class containing the main method.
 * Demonstrates the usage of GenericUtils.
 */
public class TestGenericUtils {

    public static void main(String[] args) {

        // ---------- Test reverse() with Strings ----------
        String[] words = {"Java", "Generics", "Are", "Powerful"};

        System.out.println("Original String array:");
        System.out.println(Arrays.toString(words));

        GenericUtils.reverse(words);

        System.out.println("Reversed String array:");
        System.out.println(Arrays.toString(words));


        // ---------- Test reverse() with Integers ----------
        Integer[] numbers = {1, 2, 3, 4, 5};

        System.out.println("\nOriginal Integer array:");
        System.out.println(Arrays.toString(numbers));

        GenericUtils.reverse(numbers);

        System.out.println("Reversed Integer array:");
        System.out.println(Arrays.toString(numbers));


        // ---------- Test sum() with Integer ----------
        Integer[] intValues = {10, 20, 30, 40};

        double intSum = GenericUtils.sum(intValues);
        System.out.println("\nSum of Integer array: " + intSum);


        // ---------- Test sum() with Double ----------
        Double[] doubleValues = {1.5, 2.5, 3.0};

        double doubleSum = GenericUtils.sum(doubleValues);
        System.out.println("Sum of Double array: " + doubleSum);


        // ---------- Test sum() with Float ----------
        Float[] floatValues = {2.2f, 3.3f, 4.4f};

        double floatSum = GenericUtils.sum(floatValues);
        System.out.println("Sum of Float array: " + floatSum);
    }
}
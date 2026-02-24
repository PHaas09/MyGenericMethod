/**
 * Utility class that contains generic helper methods.
 * All methods are static because this class is not meant to be instantiated.
 */
public class GenericUtils {

    /**
     * Reverses the content of the given array in-place.
     * The first element becomes the last, the last becomes the first, etc.
     *
     * @param <T>   the type of the array elements
     * @param array the array to reverse
     */
    public static <T> void reverse(T[] array) {
        if (array == null || array.length <= 1) {
            return; // nothing to reverse
        }

        int left = 0;
        int right = array.length - 1;

        // swap elements from both ends until the middle is reached
        while (left < right) {
            T temp = array[left];
            array[left] = array[right];
            array[right] = temp;

            left++;
            right--;
        }
    }

    /**
     * Calculates the sum of an array containing Numbers.
     * Only types that extend java.lang.Number are allowed.
     *
     * @param <T>   a subclass of Number (Integer, Double, Float, etc.)
     * @param array the array containing numeric values
     * @return the sum as double
     */
    public static <T extends Number> double sum(T[] array) {
        if (array == null || array.length == 0) {
            return 0.0;
        }

        double total = 0.0;

        for (T number : array) {
            // doubleValue() exists in all subclasses of Number
            total += number.doubleValue();
        }

        return total;
    }
}
package assignments.sorting;

/**
 * Sorts integers by their digits.
 */
public class RadixSort extends SortingAlgorithm<Integer> {

  /** Suppress default constructor warning. */
  public RadixSort() {}

  /**
   * Sorts an array in ascending order.
   * @param array the array to sort
   */
  public void sort(Integer[] array) {
    if (array.length < 2) return; // Stop if there are less than two numbers.

    int min = array[0]; // Min is the first number.
    int max = array[0]; // Max is the first number.

    for (int i = 0; i < array.length; i++) { // Go through every number.
      if (array[i] < min) min = array[i]; // Update min or max.
      if (array[i] > max) max = array[i];
    }

    final int BUCKETS = 10; // Create 10 buckets.
    Integer[] buffer = new Integer[array.length]; // Temporary array, same length as original.

    long range = (long) max - min; // Difference between min and max.

    for (long pos = 1; range / pos > 0; pos *= 10) { // Start with last digit, check if more digits to sort, move to the tens digits on the left and so on.
      int[] count = new int[BUCKETS + 1]; // Array with 11 positions to count numbers and find buckets.

      for (int i = 0; i < array.length; i++) { // Goes through every number.
        int digit = (int) (((long) array[i] - min) / pos % 10); // Avoid negative values and find current digit.
        count[digit + 1]++;
      }

      for (int b = 1; b <= BUCKETS; b++) { // Goes through count array.
        count[b] += count[b - 1]; // Add previous count to find where each bucket starts.
      }

      for (int i = 0; i < array.length; i++) { // Through every number.
        int digit = (int) (((long) array[i] - min) / pos % 10); // Find current digit to know which bucket it belongs to.
        buffer[count[digit]++] = array[i]; // Put number into right position in buffer and increase by one so next number wont overwrite it.
      }

      for (int i = 0; i < array.length; i++) { // Every position.
        array[i] = buffer[i]; // Copy to the original array.
      }
    }
  }

  /**
   * Tests radix sort.
   */
  public static void main(String[] args) {
    SortingAlgorithm.validate(new RadixSort());
  RadixSort sort = new RadixSort();
  Integer[] array = {345, 2, 67, 1000, 0};
  sort.sort(array);
  assert java.util.Arrays.equals(array, new Integer[]{0, 2, 67, 345, 1000});
  Integer[] array2 = {-50, 20, -100, 20, 0};
  sort.sort(array2);
  assert java.util.Arrays.equals(array2, new Integer[]{-100, -50, 0, 20, 20});
  System.out.println("RadixSort has passed all tests.");
  }
}
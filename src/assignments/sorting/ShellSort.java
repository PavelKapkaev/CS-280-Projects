package assignments.sorting;

/**
 * Sort elements using smaller and smaller gaps.
 */
public class ShellSort<T extends Comparable<T>> extends SortingAlgorithm<T> {
  /**
   * Sort an array in place using Shell sort.
   * @param array an array of objects
   */
  public void sort(T[] array) {
    int j;
    for (int gap = array.length / 2; gap > 0; gap /= 2) { // Gap is half of array length and gets devided by two after every pass.
      for (int i = gap; i < array.length; i++) { // Go through array, start at gap index.
        T temp = array[i]; // Save current value.
        for (j = i; j >= gap && temp.compareTo(array[j - gap]) < 0; j -= gap) { // Start at i, check if j greater or equal gap, compare temp with element gap positions before it, move back by gap.
          array[j] = array[j - gap]; // Move larger element to the right.
        }
        array[j] = temp; // Put into correct position.
      }
    }
  }

  /**
   * Run validation test.
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    SortingAlgorithm.validate(new ShellSort<>());
    ShellSort<Integer> sort = new ShellSort<>();
    Integer[] array = {9, 5, 3, 1, 7};
    sort.sort(array);
    assert java.util.Arrays.equals(array, new Integer[]{1, 3, 5, 7, 9});
    Integer[] array2 = {5, -3, 5, 0, -1};
    sort.sort(array2);
    assert java.util.Arrays.equals(array2, new Integer[]{-3, -1, 0, 5, 5});
    System.out.println("ShellSort has passed all tests.");
  }
}
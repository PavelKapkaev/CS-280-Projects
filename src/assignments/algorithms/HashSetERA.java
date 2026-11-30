package assignments.algorithms;
import assignments.datastructures.HashSet;

public class HashSetERA {
  /**
   * Create a set with N random values.
   * @param N number of values in the set
   * @return created set
   */
  private static HashSet<Integer> HashSet(int N) {
    HashSet<Integer> set = new HashSet<Integer>(); // Empty set.
    for (int i = 0; i < N; i++) { // Add N values.
      set.add((int) (Math.random() * N) + 1); // Random number between 1 and N.
    }
    return set;
  }

  /**
   * Test the runtime of searching a hash set.
   * @param args arguments given to the program
   */
  public static void main(String[] args) {
    for (int N = 10; N <= 1000000; N = N * 11 / 10 + 1) {
      HashSet<Integer> set = HashSet(N);
      long start = System.nanoTime();
      set.contains(N + 1);
      long end = System.nanoTime();
      double duration = (end - start) / 1e9;
      System.out.println(N + "\t" + duration);
    }
  }
}
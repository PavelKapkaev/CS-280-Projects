import assignments.datastructures.*;
import assignments.sorting.*;

public class Test {
    public static void main(String[] args) {
        if (!checkAssertions()) {
            System.err.println("""
            ERROR: Some tests rely on assertions. Please run java with the -ea option, e.g.

                java -cp lib/* -ea src/Test.java
            """);
            System.exit(1);
        }

        assert runTests(args);
        System.out.println("All tests have passed without error.");
        System.exit(0);
    }

    private static boolean checkAssertions() {
        try {
            assert false;
        } catch (AssertionError e) {
            return true;
        }
        return false;
    }

    private static boolean runTests(String[] args) {
        // Test sorting algorithms.
        /* Call additional main routines here as you create new sorting algorithms. */

        // Test data structures.
        KeyValuePair.main(args);
        /* Call additional main routines as you create new data strutures. */

        BubbleSort.main(args);
        /* Bubble sort soritng algorithm */

        InsertionSort.main(args);
        /* Insertoin sort soritng algorithm */

        SelectionSort.main(args);
        /* Selection sort soritng algorithm */

        Vector.main(args);
        /* Vector assignment */

        LinkedList.main(args);
        /* Linked List assignment */

        CircularLinkedList.main(args);
        /* Circular Linked List assignment */

        QuickSort.main(args);
        /* QuickSort soring algorithm */

        MergeSort.main(args);
        /* QuickSort soring algorithm */

        BinarySearchTree.main(args);
        /*Binary Search Tree assignment */

        AVLTree.main(args);
        /*Binary Search Tree assignment */

        PriorityEnqueuer.main(args);
        /*Binary Search Tree assignment */
    
        PriorityDequeuer.main(args);
        /*Binary Search Tree assignment */

        MinHeap.main(args);
        /*MinHeap assignment */

        TreeSort.main(args);
        /*TreeSort sorting algorithm */

        HeapSort.main(args);
        /*HeapSort sorting algorithm */

        BucketSort.main(args);
        /*BucketSort sorting algorithm */

        TreeSet.main(args);
        /*Tree set data structure */

        VectorSet.main(args);
        /*Vector set data structure */
        
        HashSet.main(args);
        /*Hash set data structure */

        HashMap.main(args);
        /*Hash map data structure */

        ShellSort.main(args);
        /*Shell sort sorting algorithm */

        RadixSort.main(args);
        /*Radix sort sorting algorithm */

        return true;
    }
}

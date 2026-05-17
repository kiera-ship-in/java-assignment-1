public class ArrayBasics {

    public static void main(String[] args) {

        int[] a = new int[10];

        // Step 2: first element = 17
        a[0] = 17;

        // Step 3: last element = 29
        a[a.length - 1] = 29;

        // Step 4: fill remaining elements with -1
        for (int i = 0; i < a.length; i++) {
            if (i != 0 && i != a.length - 1) {
                a[i] = -1;
            }
        }

        // Step 5: add 1 to each element
        for (int i = 0; i < a.length; i++) {
            a[i] = a[i] + 1;
        }

        // Step 6: print one per line
        System.out.println("Array elements (one per line):");
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }

        // Step 7: print in one line separated by commas
        System.out.println("\nArray elements (comma separated):");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i]);
            if (i < a.length - 1) {
                System.out.print(", ");
            }
        }
    }
}
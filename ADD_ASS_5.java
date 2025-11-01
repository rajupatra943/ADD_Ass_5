import java.util.*;

public class ADD_ASS_5 {

    // Task 1: Check if given list represents a MIN-HEAP
    public static boolean isMinHeap(int[] arr) {
        int n = arr.length;
        for (int i = 0; i <= (n - 2) / 2; i++) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            if (left < n && arr[i] > arr[left]) return false;
            if (right < n && arr[i] > arr[right]) return false;
        }
        return true;
    }

    // Task 2: Increase/Decrease Key in Heap
    public static void increaseKey(PriorityQueue<Integer> pq, int oldKey, int newKey) {
        if (pq.remove(oldKey)) {
            pq.add(newKey);
            System.out.println("Increased key from " + oldKey + " to " + newKey);
        } else {
            System.out.println("Element not found!");
        }
    }

    public static void decreaseKey(PriorityQueue<Integer> pq, int oldKey, int newKey) {
        if (pq.remove(oldKey)) {
            pq.add(newKey);
            System.out.println("Decreased key from " + oldKey + " to " + newKey);
        } else {
            System.out.println("Element not found!");
        }
    }

    // Task 3: Find kth largest element using Heap
    public static int findKthLargest(int[] arr, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int num : arr) {
            pq.add(num);
            if (pq.size() > k) pq.poll();
        }
        return pq.peek();
    }

    // Task 4: Heap Sort
    public static void heapSort(int[] arr) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int num : arr) pq.add(num);
        for (int i = 0; i < arr.length; i++) arr[i] = pq.poll();
    }

    // Main Program with Switch-Case
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n====== HEAP LAB EXPERIMENT MENU ======");
            System.out.println("1. Check if list is a Min-Priority Queue");
            System.out.println("2. Increase/Decrease a key in Priority Queue");
            System.out.println("3. Find kth largest element");
            System.out.println("4. Heap Sort (ascending order)");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter number of elements: ");
                    int n1 = sc.nextInt();
                    int[] arr1 = new int[n1];
                    System.out.println("Enter elements:");
                    for (int i = 0; i < n1; i++) arr1[i] = sc.nextInt();
                    if (isMinHeap(arr1))
                        System.out.println("Output: YES, it is a Min-Heap.");
                    else
                        System.out.println("Output: NO, it is not a Min-Heap.");
                    break;

                case 2:
                    PriorityQueue<Integer> pq = new PriorityQueue<>();
                    pq.addAll(Arrays.asList(8, 5, 7, 1, 6, 3, 2));
                    System.out.println("Initial Priority Queue: " + pq);
                    System.out.print("Enter old key: ");
                    int oldKey = sc.nextInt();
                    System.out.print("Enter new key: ");
                    int newKey = sc.nextInt();
                    if (newKey > oldKey)
                        increaseKey(pq, oldKey, newKey);
                    else
                        decreaseKey(pq, oldKey, newKey);
                    System.out.println("Updated Queue: " + pq);
                    break;

                case 3:
                    System.out.print("Enter number of elements: ");
                    int n3 = sc.nextInt();
                    int[] arr3 = new int[n3];
                    System.out.println("Enter elements:");
                    for (int i = 0; i < n3; i++) arr3[i] = sc.nextInt();
                    System.out.print("Enter value of k: ");
                    int k = sc.nextInt();
                    System.out.println("The " + k + "th largest element is: " + findKthLargest(arr3, k));
                    break;

                case 4:
                    System.out.print("Enter number of elements: ");
                    int n4 = sc.nextInt();
                    int[] arr4 = new int[n4];
                    System.out.println("Enter elements:");
                    for (int i = 0; i < n4; i++) arr4[i] = sc.nextInt();
                    heapSort(arr4);
                    System.out.println("Sorted array (ascending): " + Arrays.toString(arr4));
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}

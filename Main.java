import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array:");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter " + size + " elements:");

        for(int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Our array is:");

        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();

        System.out.println("Enter target:");
        int target = sc.nextInt();

        Solution solution = new Solution();

        String result = solution.twoSumExists(arr, target);
        System.out.println("Pair Exists: " + result);

        int[] indices = solution.twoSumIndices(arr, target);

        System.out.println("Indices are:");
        System.out.println("[ " + indices[0] + " , " + indices[1] + " ]");

        sc.close();
    }
}
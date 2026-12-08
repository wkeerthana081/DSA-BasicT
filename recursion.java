import java.util.Scanner;
public class recursion {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);        System.out.println("Enter the size of the array:");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter the elements of the array:");
        for(int i = 0; i < size; i++){
            arr[i] = sc.nextInt();
        }
        int sum = sumArray(arr, size);
        System.out.println("Sum of array elements: " + sum);
        sc.close();
    }

    public static int sumArray(int[] arr, int size) {
        if (size == 0) {
            return 0;
        }
        return arr[size - 1] + sumArray(arr, size - 1);
    }
}

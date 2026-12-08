import java.util.Scanner;

public class countPairs {
    public static void main(String[] args){
        //Write a Java program to count the number of pairs in an array whose sum is equal to a given target.
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of the array:");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter array elements:");
        for(int i = 0; i < size; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter target sum:");
        int target = sc.nextInt();
        int count = 0;
        for(int i = 0; i < size; i++){
            for(int j = i + 1; j < size; j++){
                if(arr[i] + arr[j] == target){
                    count++;
                }
            }
        }
        System.out.println("Number of pairs with sum " + target + ": " + count);
    }
}

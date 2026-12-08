import java.util.Scanner;
public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {10, 30, 20, 45, 34};
        System.out.println("Enter target element to search:");
        int target = sc.nextInt();
        boolean found = false;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target){
                found = true;
                break;
            }
        }
        if(found){
            System.out.println("Element found....");
        }
        else{
            System.out.println("Element not found!!!!");
        }
        sc.close();
    }
}

import java.util.Scanner;
public class Matchingelement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter array elements:");
        for(int i = 0; i < arr.length;i++){
            for(int j = 0;j < arr.length; j++){
                if(arr[i] == arr[j]){
                    System.out.println("Matching elements are: " + arr);
                }
            }
        }
    }
}

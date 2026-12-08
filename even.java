import java.util.Scanner;
public class even {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number:");
        int num = sc.nextInt();
        for(int i=0;i<=num;i++){
            if(num %2 == 0){
                System.out.println("Even numbers are:" + i);
            }
            else {
                System.out.println("Invalid");
            }
        }
        sc.close();
    }
}

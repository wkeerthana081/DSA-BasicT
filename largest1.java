import java.util.Scanner;
public class largest1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);        System.out.println("Enter a number:");
        int num = sc.nextInt();
        int largestDigit = 0;
        while(num > 0){
            int digit = num % 10;
            if(digit > largestDigit){
                largestDigit = digit;   
            }
            num = num / 10;
        }
        System.out.println("Largest digit = " + largestDigit);
    }
}

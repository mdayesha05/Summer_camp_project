package day2;
import java.util.Scanner;
public class Armstrong {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num=sc.nextInt();
        int sum=0;
        int original=sum;
        int rem;

        while(num != 0){
            rem=num%10;
            sum=sum+(rem*rem*rem);
            num=num/10;
        }
            if(sum==original){
                System.out.println(original + "is an armstrong number");
            } else {
                System.out.println(original + "is not an armstrong number");
            }
                    
    }
}
            
    
    



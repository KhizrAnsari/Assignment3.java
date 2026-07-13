import java.util.*;
public class Armstrome_Num {
public static void main(String []gg){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter your number : ");
    int n = sc.nextInt();
    int original = n;
    int sum = 0;
    while(n > 0){
        int r = n % 10;
        sum = sum +(r*r*r);
        n /= 10;
    }
    if(original == sum){
        System.out.println("Number is Armstrome : " );

    }else{
        System.out.println("Number is not Armstrome : ");
    }
    sc.close();
}    
}

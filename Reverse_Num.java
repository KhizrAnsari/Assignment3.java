import java.util.*;
public class Reverse_Num {
public static void main(String []gg){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter your number : ");
    int n = sc.nextInt();
    int r= 0;
    int rev=0;
    while( n >0){
        rev = 10*r + n%10;
            System.out.print(+rev);

        n/=10;
    }
    sc.close();
}    
}

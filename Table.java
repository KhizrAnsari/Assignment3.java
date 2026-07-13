import java.util.*;
public class Table{
    public static void main(String []gg){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int n = sc.nextInt();
                    System.out.println("The Table of a number " +n);

        for(int i=1; i<=10;i++){
            System.out.println(n*i);

        }
        sc.close();
    }
}
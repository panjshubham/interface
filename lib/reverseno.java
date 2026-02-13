import java.util.*;
public class reverseno {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();
        int r;
        long reverse=0;
        int m=n;
        while(n>0)
        {
            r=n%10;
            n=n/10;
            reverse=reverse*10+r;
        }
        System.out.print(reverse);
        
        if(reverse ==m){
            System.out.println("it is a plaindrom no");
        }
        else{
            System.out.println("it is not plaindrom no");
        }


    }
}

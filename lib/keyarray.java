import java.util.*;
public class keyarray {

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        int A[]={3,9,7,8,12,6,15,4,10};
        int key=6;
        
            System.out.println("enter the key");
         key = sc.nextInt();

        for(int i=0;i<A.length;i++)
        {
            if(A[i]==key)
            {
                System.out.println(i);
                System.exit(0);
            }
        }
        System.out.println("not found");
    }
}

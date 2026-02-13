import java.util.*;
public class findkey {
    public static void main(String[] args) {
        //write a code for find key anfd array
        Scanner sc= new Scanner(System.in);
        System.out.println("Eter key:");
        int key=sc.nextInt();
        int A[]={3,1,4,5,6,7,87};
        for(int i=0;i<A.length;i++)
        {
            if(key==A[i])
            {
          System.out.println(i);
          System.exit(0);

            }
          
        }
        System.out.println("Not found");
    }

    
}

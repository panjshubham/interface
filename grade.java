import java.util.*;
public class grade {

    public static void main(String[] args) {
        System.out.println("Enter the m1,m2,m3");
        Scanner sc = new Scanner(System.in);
        int m1=sc.nextInt();
        int m2 = sc.nextInt();
        int m3 =sc.nextInt();
        float avg=(float)(m1+m2+m3)/3;

        if(avg>=70){
            System.out.println("Grade is: A");
        }
    else if(avg>=60 && avg<70){
                System.out.println("Grade is B");

            }
            else if
                (avg>=50 && avg<60){
            System.out.println("Grade is C");

            }
            else if(avg>=40 && avg<50)
                System.out.println("Grade D");
            
        }
        
            {
            System.err.println("Grade E");
        }


    }
    



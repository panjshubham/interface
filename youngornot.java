import java.util.*;
public class youngornot {

    public static void main(String[] args) {
        System.out.println("Enter the age");
        Scanner sc = new Scanner (System.in);
        int age = sc.nextInt();

        if(age>=18){
            System.out.println("younger");

        }
        else{
            System.out.println("not younger");
        }

    }
}

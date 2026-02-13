import java.util.*;
public class arithmaticmenu {
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("ADD");
        System.out.println("SUB");
        System.out.println("MUL");
        System.out.println("DIV");
         System.out.println("Enter value of x");
        System.out.println("Enter value of y");

         int x = scan.nextInt();
         int y = scan.nextInt();
         

         System.out.println("Enter option in word:");
         String option = scan.nextLine();
         option =option.toUpperCase();

         switch(option){

            case "ADD":System.out.println("addition is"+(x+y));
            break;
            case"SUB":System.out.println("SUbstraction is"+(x-y));
            break;
            case "MUL":System.out.println("multiplication:"+(x*y));
            break;
            case "DIV":System.err.println("division is"+(x%y));

         }


    }
}

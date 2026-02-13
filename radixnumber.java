import java.util.*;
public class radixnumber {

    public static void main(String[] args) {
        Scanner scan = new Scanner (System.in);
        String num;
        System.out.println("Enter the number");
         num = scan.nextLine();


        if(num.matches("[01]+")){
            System.out.println("it is binary Number radix :2");

        }
        else if(num.matches("[0-7]+")){
            System.out.println("number is octal radix is 8 ");

        }
        else if(num.matches("[0-0A-F]+")){
            System.out.println("number is Hexadecimal radix is 15");
        }
        else if(num.matches("[0-9]+")){
            System.err.println("decimal radix 10");
        }

      


        
    }
}

import java.util.*;
public class displayname {

    public static void main(String[] args) {
        System.out.println("Enter the day:");
        Scanner scan = new Scanner(System.in);
        int day = scan.nextInt();

        if(day==1){
            System.out.println("monday");
        }
        if(day==2){
            System.out.println("tuesday");
        }
        if(day==3){
            System.out.println("wednesday");
        }

        if(day==4){
            System.out.println("thrusday");
        }
        if(day==5){
            System.out.println("friday");
        }
        if(day==6){System.out.println("saturday");

        }
        if(day==7){
            System.out.println("sunday");
        }
        else{
            System.out.println("it is a invalid number");
        }


    }
}

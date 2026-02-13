import java.util.*;
public class weekname {

    public static void main(String[] args) {
        
        System.out.println("Enter the day ");
        Scanner scan = new Scanner(System.in);
        int day=scan.nextInt();

        if(day==1){
            System.out.println("monday");
        }
        else if(day==2){
            System.out.println("tuesday");
        }
       else if(day==3){
            System.out.println("wednesday");
        }
        else if(day==4){
            System.out.println("thrusday");
        }
        else if(day==5){
            System.out.println("friday");
        }
        else if(day==6){
            System.out.println("saturday");
        }
        else if(day==7){
            System.out.println("sunday");
        }
        else{
            System.out.println("invalid number");
        }

    }
}

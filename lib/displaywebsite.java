import java.util.*;
public class displaywebsite {
public static void main(String[] args) {
    Scanner scan = new Scanner (System.in);
    System.out.println("Enter the url");
    String url= scan.nextLine();
    String ext= url.substring(url.lastIndexOf(".")+1);

    switch(ext){

        case "com" : System.out.println("commercial");
        break;
        case "org" : System.out.println("organization");
        break;
        case"gov":System.out.println("goverment");
        break;
        case"net":System.out.println("network");
        break;
        default:System.out.println("invalid");

    }


}    
}

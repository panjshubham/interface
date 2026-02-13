import java.util.*;
public class findwebsite {

    public static void main(String[] args) {
         
        Scanner scan = new Scanner(System.in);
        System.out.println("enter the url");
      String url = scan.nextLine();
 String protocal = url.substring(0,url.indexOf(":"));

       if(protocal.equals("http")){
        System.out.println("hyper text transport");

       }   
       else if(protocal.equals("ftp")){
        System.out.println("file transport protocal");
       }
       String ext = url.substring(url.lastIndexOf(".")+1);

       if(ext.equals("com")){
        System.err.println("commercial");
       }
       else if(ext.equals("org"))
       {
        System.out.println("organization");
       }
       else if (ext.equals("net")){
        System.out.println("network");
       }
     
       
          

    }
}

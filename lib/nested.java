import java.util.*;
public class nested {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //estedloop
        for(int i=1;i<=5;i++)
        {
            for(int j=1;i<=5;j++)
            {
                System.out.println("("+i+","+j+")");
            }
            System.out.println(",");
        }
    }
}

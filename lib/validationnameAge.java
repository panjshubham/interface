import java.util.*;
public class validationnameAge {
    static validate(String name){
        
        return name.matches("[a-zA-Z\\S]+");
    }

    static validate(int age)
    {
        return age<=3 && age<=15;

    }

    public static void main(String[] args) {
        
        System.out.println(validate(shubham));
        System.out.println(validate(13));
    }
    
}

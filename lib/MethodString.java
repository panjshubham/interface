public class MethodString {
    int max(int x,int y)
    {

    
    return x>y?x:y;
    }
    String userName(String email){
        int a=email.indexOf('e');
        String name=email.substring(0,a); 
        return name;
    }
    
}

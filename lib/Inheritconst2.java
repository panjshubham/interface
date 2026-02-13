 package Inheritconst2;
 class parent2 {
    public parent2()
    {
        System.out.println("parents construction");
    }
    
}
class child extends parent2
{
    public child()
    {
        System.out.println("child construction");
    }
}
class Grandchild extends parent2{
    public Grandchild()
    {
        System.out.println("child construction");
    }
}
public class Inheritconst {
    public static void main(String[] args) {
        child c=new child();
    }
}
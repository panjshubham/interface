
class parent{
    public parent()
    {
        System.out.println("parent construction");
    }
}
class child extends parent
{
    public child()
    {
        System.out.println("child condtruction");
    }
}
public class Inheritconst{
    public static void main(String[] args) {
        parent p=new parent();
        child c=new child();
    }
}
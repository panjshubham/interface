package inheritantconst;
class parent
{
    public parent()
    {
        System.out.println("parent constructor");
    }
}
class child extends parent{
    public child()
    {
        System.out.println("child constructor");
    }

}
class grandchild extends parent
{
    public grandchild(){

    
    System.out.println("grandchild");
}
}
public class inheritanconst{


public static void main(String [] args)
{
child c =new child();
}
}
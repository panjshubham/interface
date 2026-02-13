
public class incersesizeofarray {

    public static void main(String[] args) {
        int A[]={8,6,10,2,9};
        int B[]=new int[2*A.length];
        for(int i=0;i<A.length;i++)
            System.out.print(A[i]+",");
        System.out.println("");
        for(int i=0;i<A.length-1;i++)
        {
            B[i]=A[i];

        }
        A=B;
        B=null;
        for(int i=0;i<A.length;i++)
            System.out.print(A[i]+",");
        System.out.println("");
    }
}

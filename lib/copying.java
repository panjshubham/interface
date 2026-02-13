public class copying {

    public static void main(String[] args) {
        int A[]={7,8,6,54,5};
        int B[]=new int[5];
        for(int i=0;i<A.length-1;i++)
            System.out.print(A[i]+",");
        System.out.println("");

        for(int i=0;i<A.length;i++)
        {
           B[i]= A[i];
        }
         for(int i=0;i<B.length-1;i++)
            System.out.print(B[i]+",");
        System.out.println("");
    }
    
}

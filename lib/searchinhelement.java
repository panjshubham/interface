public class searchinhelement {

    public static void main(String[] args) {
        
        int A[]={2,4,5,6,7,98,6};
        int max=A[0];
        for(int i=0;i<A.length;i++)
        {
            if(A[i]>max)
            {
                max=A[i];
            }
            
    
        }
        System.out.println(max);
    }
}

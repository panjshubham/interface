public class rotation {

    public static void main(String[] args) {
        int A[]={2,45,6,76,87,8};
        int temp=A[0];
        for(int i=1;i<A.length;i++)
        {
            A[i]=A[A.length-1];
            

        A[A.length-1]=temp;
            System.out.println(temp);

        }
        for(int x:A){
            System.out.println("rotated array:"+x);
        }
        

    }
}

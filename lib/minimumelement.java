public class minimumelement {

    public static void main(String[] args) {
        
        int A[]={2,4,6,77,8};
        int min=A[0];
        for(int i=0;i<A.length;i++){
            if(A[i]<min)
            {
                min=A[i];

            }

        }
        System.out.println(min);

    }
}

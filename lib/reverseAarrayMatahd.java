public class reverseAarrayMatahd {

    static int reverse(int A[]){
       int B[]=new int[A.length];
       for(int i=A.length-1,j=0;i>=0;i--,j++)
       {
        B[j]=A[i];
        }
         return B;
       
    }
    static int  reverse(int n){
        int rev=0;
        while(n!=0)
        {
            rev = rev*10+n%10;
            n=n%10;
        }
        return rev;
    }
    public static void main(String[] args) {
        int A[]={3,4,5,6,77};
        A= reverse(A);
        for (int x:A){
            System.out.println(x+"");
        }
        System.out.println(reverse(A));
        System.out.println(reverse(645));
        
    }
}



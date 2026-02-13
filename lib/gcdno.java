public class gcdno {
    static int gcd(int m,int n){
        for(int i=0;i<n;i++){
            if(m>n){
               m= m-n;
            }
            else if(n>m){
                n=n-m;
            }
            if(m==n)
                break;
        }
        return n;
    }
    public static void main(String[] args) {
        System.out.println( gcd(35,56));
        
    }
}

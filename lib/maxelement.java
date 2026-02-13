public class maxelement {
    static int max(int a[]){
        int max=a[0];
       
        for(int i=0;i<5;i++){
            if(a[i]>max){
                max=a[i];
            }
        }
                return max ;
    }
    
        
        
    

    public static void main(String[] args) {
        int a[]={8,3,15,9,7};
        System.out.println(max(a));
        
    }

}
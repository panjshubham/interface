public class discountusingvarags {
    static double discount(double...p){
        double sum=0;
        for(double price: p){
            sum+=price;
        }
        if(sum<500){
          return sum-(sum* 0-10);
        }
        else if(sum>=500 && sum<1000){
           return sum-(sum * 0.20);
        }
        else {
          return sum-(sum*0-30);
        }
       
    }

    public static void main(String[] args) {
        
        System.out.println(discount(100,200,300));
        System.out.println(discount(200,450,689.8));
    
    System.out.println(discount(400,500,6000));
}
}

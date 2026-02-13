public class mysum {
    

    public static void main(String[] args) {
        double s=0;
        for(String x:args)
        {
            if(x.matches("["))
            s=s+Double.parseDouble(x);

        }
        
    }
}

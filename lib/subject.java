public class subject {
    public String subID;
    public String name;
    public int maxmarks;
    public double marksobtain;
    public subject(String subID,String name,int maxmarks){
        this.subID=subID;
        this.name=name;
        this.maxmarks=maxmarks;
    }
    
    public String getsubID()
    {
        return subID;
    }
    public String getname()
    {
        return name;
    }
    public int getmaxmarks()
    {
        return maxmarks;
    }
    public double getmarksobtain()
    {
        return marksobtain;
    }
    public void setmaxmarks(int m){
        maxmarks =m;
    }
    public void setmarksobtain(double maxm){
        marksobtain=maxm;
    }
    boolean isQualified()
    {
        return marksobtain>=maxmarks/10*4;
    }
    public String toString()
    {
        return"\n subID:"+subID+ "\n Name"+name+"\n marksobtain:"+marksobtain;
    }

    public class SCLoops{

    }
public static void main(String[] args) {
    subject sub[]=new subject[3];
     sub [0]=new subject("s101","ds",100);
    sub [1]=new subject("s102","Algorithm",100);
    for(subject s:sub)
        System.out.println(s);
}
    
}
    


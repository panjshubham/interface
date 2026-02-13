public class student3 {
    public String subID;
    public String name;
    public int maxmarks;
    public double marksobtain;
    public student3(String subID,String name,int maxmarks){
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
    student3 sub[]=new student3[3];
     sub [0]=new student3("s101","ds",100);
    sub [1]=new student3("s102","Algorithm",100);
    sub [2]=new student3("s100","operatingbsystem",90);
    for(student3 s:sub)
        System.out.println(s);
}
    
}

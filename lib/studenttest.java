public class studenttest {
    public int roll;
    public String name;
    public String course;
    public double m1,m2,m3;
    
    public double average()
    {
        return (m1+m2+m3)/3;
    }
    public char grade()
    {
        if(average()>=60)
            return 'A';
        else
            return 'B';

    }
    public String detail()
    {
        return "roll no:"+roll+"\n"+"name:"+name+"\n"+"course:"+course+"\n";
    }

    
    public static void main(String[] args) {
        studenttest s1 = new studenttest();
            s1.roll= 93;
            s1.name="shubham panjiyara";
            s1.course="Electronic and communication ";
            s1.m1=87;
            s1.m2=56;
            s1.m3=60;
            System.out.println("average:"+s1.average());
            System.out.println("detail:\n"+s1.detail());

    }
        
    }


public class validatename {
    boolean  validate(String name){
        return name.matches("[a-zA-Z\\s]+");
    }
    boolean validate(int age){
        return age>=3 && age<=15;
    }

    public static void main(String[] args) {
        validatename obj=new validatename();

        System.out.println(obj.validate("shubham"));
        System.out.println(obj.validate(13));
        
    }
}

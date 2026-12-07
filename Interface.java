interface A
{
    int age=44;//static and final variables in final.
    String name="Sam";

    public void show();//declaration
    public void config();
}
class B implements A{
    public void show()
    {
        System.out.println("in A show");
    }
    public void config()
    {
        System.out.println("in B config");
    }
}



public class Interface
{
    public static void main(String[]args)
    {
A obj;
obj=new B();//object creation other method
obj.show();//method calling.
obj.config();
System.out.println(A.name);//for variables of static no need of obj creation.
    }
}
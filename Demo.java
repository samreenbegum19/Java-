 abstract  class A{
    public abstract void show();
}
//class B extends A{ this method is used for abstract class because we cant create obj of abstract.
   // public void show()
    //{
     //   System.out.println("in B show");
    //}
//}
public class Demo
{
    public static void main(String[]args)
    {
//A obj=new B();
//obj.show();
//we can use anonymous inner class instead of inhert 
A obj=new A() {
    public void show()
    {
        System.out.println("in new show");//other method of method creation in object creation itself.
    }
};
obj.show();
    }
}
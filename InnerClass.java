class A{
    public void show()
    {
        System.out.println("in show");
    }
     static class B{

        public void config()
            {
                System.out.println("in config");
            }
        

    }
}


public class InnerClass
{
    public static void main(String []args)
    {
A obj=new A();
obj.show();
//A.B obj1=obj.new B();//with static class obj creation
A.B obj1=new A.B();//with static class obj creation
obj1.config();
    }
}
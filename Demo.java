enum Status
{
    Running,Failed,Pending,Sucess;
}


public class Demo {
    public static void main(String args[])
    {
Status s = Status.Running;
if(s==Status.Running)
{
    System.out.println("All good");
}
else if(s==Status.Failed)
{
System.out.println("Try again");
}
else if(s==Status.Pending)
{
System.out.println("Please wait");
}
else 
{
    System.out.println("Done");
}
    }
}

enum Status{
    Running,Pending,Sucess,Failed;
}


public class EnumDemo
{
    public static void main(String[] args) {
       // Status s=Status.Running;
       // System.out.println(s);
      // numbering we use ordinal
     // Status s=Status.Failed;
     // System.out.println(s.ordinal());
     int i=5;
     Status [] ss=Status.values();
     System.out.println(ss);//it execute all status  at once.
for(Status s:ss)//ENHANCED FOR LOOP.
    	{
    		System.out.println(s);
    		System.out.println(s+" : "+s.ordinal());
    	}
    }
}
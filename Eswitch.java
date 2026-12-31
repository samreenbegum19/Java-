enum Status{
    Running,Pending,Sucess,Failed;
}

public class Eswitch {
    public static void main (String args[])
{
Status s = Status.Pending;
switch(s)
{
    case Running:
        System.out.println("all good");
        break;
        case Pending:
            System.out.println("please wait");
            break;
            case Failed:
                System.out.println("try again");
                break;
                default:
                    System.out.println("done");
                    break;
}

}
}

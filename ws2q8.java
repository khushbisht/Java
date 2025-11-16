import java.util.*;
public class ws2q8
{
    String s; String arr[]; String n=""; String s1;
    void input()
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter String: ");
        s= sc.nextLine();
        arr= s.split("[?,.,!,\\s]");
        System.out.println("Enter string to search");
        s1= sc.next();
    }

    boolean isRotation()
    {
        n=s+s;
       
        if(n.contains(s1))
        {
            return true;
        }
       
        else
        {
            return false;
        }
    }

    void display()
    {
        boolean flag= isRotation();
        if(flag)
        {
            System.out.println("There is a rotation of the word present");
        }

        else
        {
            System.out.println("There is not a rotation of the word present");
        }
    }

    public static void main(String args[])
    {
        ws2q8 obj= new ws2q8();
        obj.input();
        obj.display();
    }
}
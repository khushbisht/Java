import java.util.*;
public class RemVow
{
    String str,newstr;
    RemVow()
    {
        str="";
        newstr="";
    }

    void getStr()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Input a String");
        str=sc.nextLine();
    }

    void recRemove(int i)//i=0
    {
        if(i==str.length())
            return;
        if("aeiouAEIOU".indexOf(""+str.charAt(i))==-1)
            newstr+=str.charAt(i);
        recRemove(++i);
    }

    void display()
    {
        recRemove(0);
        System.out.println("Original: "+str+"\nNew String: "+newstr);
    }

    public static void main(String args[])
    {
        RemVow v=new RemVow();
        v.getStr();
        v.display();

    }
}

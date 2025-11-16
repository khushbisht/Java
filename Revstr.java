import java.util.*;
public class Revstr
{
    String Str,Revst;
    Revstr()
    {
        Str="";
        Revst="";

    }

    void getStr()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Input a string");
        Str=sc.nextLine();
    }

    void recReverse(int n)//n=size-1
    {
        if(n<0)
            return;
        Revst+=Str.charAt(n);
        recReverse(--n);
    }

    void check()
    {
        recReverse(Str.length()-1);
        System.out.println("Original: "+Str+"\nReverse: "+Revst);
        System.out.println((Str.equalsIgnoreCase(Revst))?"Palindrome!":"Not a Palindrome");
    }

    public static void main(String args[])
    {
        Revstr m=new Revstr();
        m.getStr();
        m.check();
    }
}

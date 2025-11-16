import java.util.*;
public class Palin
{
    int num;
    int revnum;
    Palin()
    {
        num=0;
        revnum=0;
    }

    void accept()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Input a number to check whether it is Palindrome or not");
        num=sc.nextInt();
    }

    void reverse(int y)
    {
        if(y==0)
        {
            revnum/=10;
            return;
        }
        revnum+=y%10;
        revnum*=10;
        reverse(y/10);

    }

    void check()
    {
        reverse(num);
        System.out.println((revnum==num)?"It is Palindrome":"It is not Palindrome");
    }

    public static void main(String args[])
    {
        Palin p=new Palin();
        p.accept();
        p.check();
    }

}

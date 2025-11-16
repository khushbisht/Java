import java.util.*;
public class Perfect
{
    int num;
    Perfect(int nn)
    {
        num=nn;
    }

    int sumofFact(int i)//make sure to pass i=num-1
    {
        if(i<=0)
            return 0;
        if(num%i==0)
            return i+sumofFact(--i);
        else
            return sumofFact(--i);

    }

    void check()
    {
        System.out.println((num==sumofFact(num-1))?"Perfect Number!":"Not a Perfect Number!");
    }

    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Input a number to check if it is Perfect or not");
        Perfect p=new Perfect(sc.nextInt());
        p.check();

    }
}

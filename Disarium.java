import java.util.*;
public class Disarium
{
    int num;
    int size;
    Disarium(int nn)
    {
        num=nn;
        size=0;
    }

    void countDigit()
    {
        size=Integer.toString(num).length();
    }

    int sumofDigits(int n, int p)//n=num and p=size and base case is p=0
    {
        if(p==0)
            return 0;
        return (int)(Math.pow(n%10,p))+sumofDigits(n/10,--p);
    }

    void check()
    {
        System.out.println((num==sumofDigits(num,size))?"It is Disarium Number":"It is not a Disarium Number");
    }

    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Input a number to check if it is Disarium or not..");
        Disarium m= new Disarium(sc.nextInt());
        m.countDigit();
        m.check();
    }
}

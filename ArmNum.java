import java.util.*;
public class ArmNum
{
    int n,l;
    ArmNum(int nn)
    {
        n=nn;
        l=Integer.toString(n).length();
    }

    int sum_pow(int i)
    {
        if (i==0)
            return 0;
        return (int)(Math.pow(i%10,l))+sum_pow(i/10);

    }

    void isArmstrong()
    {
        if(n==sum_pow(n))
            System.out.println("The number is armstrong");
        else
            System.out.println("This is not Armstrong");
    }

    public static void main(String args[])
    {

        Scanner sc=new Scanner(System.in);
        System.out.println("Input a number to check if it is Armstrong");
        ArmNum l= new ArmNum(sc.nextInt());
        l.isArmstrong();
    }
}

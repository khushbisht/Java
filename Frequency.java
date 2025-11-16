import java.util.*;
public class Frequency
{
    String text;
    int countand;
    int countan;
    int len;
    Frequency ()
    {
        text="";
        countand=0;
        countan=0;
        len=0;
    }

    void accept (String n)
    {
        text=n.toLowerCase();
    }

    void checkand_anfreq()
    {
        String w[]=text.split(" ");
        for (int i=0;i<w.length;i++)
        {
            if (w[i].equals("an"))// w[i].indexOf("an")>=0)
            {
                countan++;
            }
            else if (w[i].equals("and"))
            {
                countand++;
            }
        }
    }

    void display()
    {
        System.out.println("Frequency of 'and': "+countand);
        System.out.println("Frequency of 'an': "+countan);
    }

    public static void main ()
    {
        Scanner sc=new Scanner(System.in);
        Frequency f=new Frequency();
        System.out.println("Enter sentence");
        String s1=sc.nextLine();
        f.accept(s1);
        f.checkand_anfreq();
        f.display();
    }
}
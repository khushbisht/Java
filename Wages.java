import java.util.*;
class Wages extends Worker
{
    int Hrs;
    double rate;
    double Wage;
    Wages(String m,double d,int h, double rate)
    {
        super(m,d);
        Hrs=h;
        this.rate=rate;
    }

    double overtime()
    {
        return Hrs*rate;
    }

    void display()
    {
        Wage=overtime()+Basic;
        super.display();
        System.out.println("Rate:\tHours worked\tTotal Wage");
        System.out.println(rate+"\t"+Hrs+"\t\t"+Wage);
    }

    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your name, base pay, hours worked overtime");
        Wages w=new Wages(sc.nextLine(),sc.nextDouble(),sc.nextInt(),30.75);
        w.overtime();
        w.display();
    }
}

class Worker
{
    String name;
    double Basic;
    Worker(String l, double d)
    {
        name=l;
        Basic=d;
    }

    void display()
    {
        System.out.println("Worker's name\tBasic Name");
        System.out.println(name+"\t\t"+Basic);
    }
}

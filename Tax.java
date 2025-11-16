import java.util.*;

class Tax extends Employee

{

    double deductions;

    int tax;

    Tax(String s, long m, double d, String p)

    {

        super(s,m,d,p);

        deductions=0.0;

        tax=0;

    }

    double calNetSalary()

    {

        if(Gender.toLowerCase().equals("male"))

        {

            if(grossSalary<=150000)

            {

                deductions=0.05*grossSalary;

                tax=5;


            }

            else if(grossSalary<=650000)

            {

                deductions=0.1*grossSalary;

                tax=10;


            }

            else if(grossSalary<=1650000)

            {

                deductions=0.15*grossSalary;

                tax=15;


            }

            else if(grossSalary<=2650000)

            {

                deductions=0.2*grossSalary;

                tax=20;


            }

            else

            {

                deductions=0.3*grossSalary;

                tax=30;


            }

        }

        else if(Gender.toLowerCase().equals("female"))

        {

            if(grossSalary<=150000)

            {

                deductions=0.00*grossSalary;

                tax=0;


            }

            else if(grossSalary<=650000)

            {

                deductions=0.1*grossSalary;

                tax=10;


            }

            else if(grossSalary<=1650000)

            {

                deductions=0.15*grossSalary;

                tax=15;


            }

            else if(grossSalary<=2650000)

            {

                deductions=0.2*grossSalary;

                tax=20;


            }

            else

            {

                deductions=0.3*grossSalary;

                tax=30;


            }

        }

        return grossSalary-deductions;

    }

    void show()

    {

        super.show();

        System.out.println("Tax\tDeductions\tSalary after Tax");

        System.out.println(tax+"%\t"+deductions+"\t\t"+calNetSalary());

    }

    public static void main(String args[])

    {

        System.out.println("Input your name, employee code, taxable salary and your gender(Male or Female)");

        Scanner sc=new Scanner(System.in);

        Tax t= new Tax(sc.next(),sc.nextLong(),sc.nextDouble(),sc.next());

        t.calNetSalary();

        t.show();

    }

}

class Employee

{

    String name;

    long empCode;

    double grossSalary;

    String Gender;

    Employee(String s,long m,double d,String p)

    {

        name=s;

        empCode=m;

        grossSalary=d;

        Gender=p;

    }

    void show()

    {

        System.out.println("Name\tEmployee Code\tGross Salary\tGender");

        System.out.println(name+"\t"+empCode+"\t\t"+grossSalary+"\t"+Gender);

    }


}
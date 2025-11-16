import java.util.*;


public class Mean

{

    int arr[][];

    int n,m;


    Mean(int mm,int nn)

    {

        m=mm;

        n=nn;

        arr=new int[m][n];

    }


    void fillArray()

    {

        Scanner sc=new Scanner(System.in);

        for(int i=0;i<m;i++)

        {

            System.out.println("Enter row "+i+" : ");

            for(int j=0; j<n; j++)

            {

                System.out.println("Enter column "+j+" : ");

                arr[i][j]=sc.nextInt();

            }

        }

    }


    Mean meanArray(Mean B)

    {

        Mean marr=new Mean(m,n);

        for(int i=0; i<m;i++)

            for(int j=0;j<n;j++)

                marr.arr[i][j] = (this.arr[i][j]+B.arr[i][j])/2;

        return marr;

    }


    void display()

    {

        for(int i=0;i<this.m;i++)

        {

            for(int j=0; j<this.n; j++)

                System.out.print(this.arr[i][j]+"\t");

            System.out.println(); 

        }  

    }


    public static void main(String args[])

    {

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter numer of rows");

        int m=sc.nextInt();

        System.out.println("Enter number of columns");

        int n=sc.nextInt();

        Mean A =new Mean(m,n);

        System.out.println("Enter elements of first Array");

        A.fillArray();

        Mean B=new Mean(m,n);

        System.out.println("Enter elements of Second Array");

        B.fillArray();

        Mean mArr= A.meanArray(B );

        System.out.println("The First Array is : ");

        A.display();

        System.out.println("The Second Array is : ");

        B.display();

        System.out.println("The Mean Array of the two array is : ");

        mArr.display();

    }

}
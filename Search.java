import java.util.*;
public class Search
{
    String str;
    int len;
    String sear;
    Search()
    {
        str="";
        len=0;//length of string
        sear="";
    }

    void getStr()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Input the string sentence");
        str=sc.nextLine();
        len=str.length();
    }

    int recBinary(String w, int i)//i will be 0
    {
        String A[]=w.split("[ ]+");
        if(i==A.length)
            return 0;
        if(A[i].toLowerCase().equals(sear.toLowerCase()))
        {
            System.out.println(sear+" found at position "+(str.indexOf(A[i])+1)+" of the sentence:\n"+str+"\n");
            return 1;
        }
        else
            return recBinary(w,++i);
    }

    void display()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Input word to be found");
        sear=sc.next();
        if(1==recBinary(str,0))
            System.out.println(sear+"(the word) is present in string");
        else
            System.out.println(sear+"(the word) is not present in string:\n"+str);
    }

    public static void main(String args[])
    {
        Search m=new Search();
        m.getStr();
        m.display();
    }

}

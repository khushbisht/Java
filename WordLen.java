import java.util.*;
public class WordLen
{
    String str;
    String word;
    int len;
    WordLen()
    {
        str="";
        word="";
        len=0;
    }

    void getStr()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Input the string");
        str=sc.nextLine();
    }

    void recWordLen(int i)//i=0
    {
        if(i==str.length())
        {
            System.out.println(word+"\nLength= "+len);
            return;
        }
        if((str.charAt(i)+"").equals(" "))
        {
            if((str.charAt(i-1)+"").equals(" "))
            {
                recWordLen(++i);
                return;
            }
            System.out.println(word+"\nLength= "+len);
            len=0;
            word="";
            recWordLen(++i);
            return;
        }
        word+=str.charAt(i);
        len++;
        recWordLen(++i);
    }

    public static void main(String args[])
    {
        WordLen o=new WordLen();
        o.getStr();
        o.recWordLen(0);
    }
}

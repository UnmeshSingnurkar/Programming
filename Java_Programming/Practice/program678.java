import java.io.*;
import java.util.Scanner;

class program677
{
    public static void main(String A[]) throws Exception
    {
        String Fname = null;
        Scanner sobj = new Scanner(System.in);
        File fobj = null;
        FileInputStream fiobj = null;

        System.out.println("Enter File Name :");
        Fname = sobj.nextLine();

        fobj = new File(Fname);

        fiobj = new FileInputStream(fobj);

        byte Arr[] = new byte[50];

        //char brr[] = new char[50];

        if(fobj.exists())
        {
            fiobj.read(Arr);

            //for(int i = 0;i < Arr.length; i++)
            //{
            //    brr[i] = (char)(Arr[i]);
            //}
            //System.out.println(brr);

            System.out.println(new String(Arr));
        }
        else
        {
            System.out.println("There is no such file");
        }
    }
}
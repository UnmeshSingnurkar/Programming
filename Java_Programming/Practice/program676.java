import java.io.*;
import java.util.Scanner;

class program672
{
    public static void main(String A[]) throws Exception
    {
        String Fname = null;
        Scanner sobj = new Scanner(System.in);
        File fobj = null;
        FileOutputStream foobj = null;

        System.out.println("Enter File Name :");
        Fname = sobj.nextLine();

        fobj = new File(Fname);

        foobj = new FileOutputStream(fobj);

        String Data = "Marvellous Infosystems";

        byte Arr[] = Data.getBytes();

        if(fobj.exists())
        {
            foobj.write(Arr);     
        }
        else
        {
            System.out.println("There is no such file");
        }
    }
}
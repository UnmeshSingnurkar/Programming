import java.io.*;
import java.util.Scanner;

class program684
{
    public static void main(String A[]) throws Exception
    {
        String FnameSrc = null;
        String FnameDest = null;

        int iRet = 0;

        Scanner sobj = new Scanner(System.in);

        File fobjScr = null;
        File fobjDest = null;

        FileInputStream fiobj = null;
        FileOutputStream foobj = null;

        System.out.println("Enter Source File Name :");
        FnameSrc = sobj.nextLine();

        System.out.println("Enter Destination File Name :");
        FnameDest = sobj.nextLine();

        fobjScr = new File(FnameSrc);
        fobjDest = new File(FnameDest);

        fiobj = new FileInputStream(fobjScr);
        foobj = new FileOutputStream(fobjDest);

        fobjDest.createNewFile();

        byte Buffer[] = new byte[100];

        if(fobjScr.exists())
        {
            String str = null;

            while((iRet = fiobj.read(Buffer)) != -1)
            {      
                foobj.write(Buffer,0,iRet);
            }

            fiobj.close();
            foobj.close();
        }
        else
        {
            System.out.println("There is no such file");
        }
    }
}
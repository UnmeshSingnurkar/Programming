import java.io.*;
import java.util.Scanner;

class program692
{
    public static void main(String A[]) throws Exception
    {
        Scanner sobj = new Scanner(System.in);
        String FolderName = null;
        String PackFileName = null;
        
        int iRet = 0;

        FileOutputStream foobj = null;
        FileInputStream fiobj = null;

        System.out.println("Enter Folder Name :");
        FolderName = sobj.nextLine();

        System.out.println("Enter the Name of Packed file :");
        PackFileName = sobj.nextLine();

        File fobjFolder = new File(FolderName);

        if(fobjFolder.exists() && fobjFolder.isDirectory())
        {
            System.out.println("Folder Exists");

            File fobjPack = new File(PackFileName);
            fobjPack.createNewFile();       // Pack file gets created

            foobj = new FileOutputStream(fobjPack);

            File fArr[] = fobjFolder.listFiles();
            
            System.out.println("Number of Files in Folder : "+fArr.length);

            byte Buffer[] = new byte[1024];
            
            for(int i = 0; i < fArr.length; i++)
            {
                fiobj = new FileInputStream(fArr[i]);

                System.out.println(fArr[i].getName());
            
                while((iRet = fiobj.read(Buffer)) != -1)
                {
                    foobj.write(Buffer,0,iRet);
                }

                fiobj.close();
            }

            foobj.close();
            sobj.close();
        }
        else
        {
            System.out.println("There is no such Folder");
        }
    }
}
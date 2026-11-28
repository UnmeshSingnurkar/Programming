import java.io.*;

class program664
{
    public static void main(String A[]) throws IOException
    {
        FileWriter fwobj = new FileWriter("Demo.txt");

        fwobj.write("Jay Ganesh...");

        fwobj.close();  // Important (if not closed the file data will not be written in the file)
    }
}
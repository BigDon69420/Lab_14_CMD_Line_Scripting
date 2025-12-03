import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;
public class DataSaver
{
    public static void main(String[] args)
    {
        Scanner pipe = new Scanner(System.in);
        ArrayList <String>recs = new ArrayList<>();
        boolean done = false;
        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath() + "\\src\\data.csv");
        try
        {
            OutputStream out =
                    new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer =
                    new BufferedWriter(new OutputStreamWriter(out));
            do {
                recs.add(SafeInput.getNonZeroLenString(pipe, "Please enter your first name"));
                recs.add(", ");
                recs.add(SafeInput.getNonZeroLenString(pipe, "Please enter your last name"));
                recs.add(", ");
                recs.add(SafeInput.getRegExString(pipe,"Please enter your 6 digit ID number","^[0-9]{6,6}$"));
                recs.add(", ");
                recs.add(SafeInput.getNonZeroLenString(pipe,"Please enter your email"));
                recs.add(", ");
                recs.add(SafeInput.getRegExString(pipe,"Please enter your year of birth","^[0-9]{4,4}$"));
                boolean over = SafeInput.getYNConfirm(pipe, "If you are finished, type yes, otherwise type no to add another entry");
                done = over;
                for(String rec : recs)
                {
                    writer.write(rec, 0, rec.length());
                }
                writer.newLine();
                recs.clear();
            }while(!done);
            writer.close();
            System.out.println("Data file written!");
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }

    }

}


import javax.swing.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class FileScan {
    public static void main(String[] args)
    {
            JFileChooser chooser = new JFileChooser();
            Scanner inFile;
            Path target = new File(System.getProperty("user.dir")).toPath();
            target = target.resolve("src");
            chooser.setCurrentDirectory(target.toFile());
            String line = "";
            int wordsCount = 0;
            String copyOfFile = "";
            int lineLength = 0;
            int charLength = 0;
            if(args.length < 1) {
                try {
                    if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                        target = chooser.getSelectedFile().toPath();  // this is a File object not a String filename
                        inFile = new Scanner(target);
                        while (inFile.hasNextLine()) {
                            line = inFile.nextLine();
                            String words[] = line.split("\\s+");
                            charLength = charLength + line.length();
                            wordsCount = wordsCount + words.length;
                            System.out.println(line);
                            lineLength++;
                        }
                        System.out.println();
                        System.out.println("The name of the file is: " + target.getFileName());
                        System.out.println("The number of lines in the text is: " + lineLength);
                        System.out.println("The words in the file is: " + wordsCount);
                        System.out.println("The number of characters in the file is: " + charLength);
                        inFile.close();
                    } else   // User did not pick a file, closed the chooser
                    {
                        System.out.println("Sorry, you must select a file! Terminating!");
                        System.exit(0);
                    }
                } catch (FileNotFoundException e) {
                    System.out.println("File Not Found Error");
                    e.printStackTrace();
                } catch (IOException e) // code to handle this exception
                {
                    System.out.println("IOException Error");
                    e.printStackTrace();
                }
            }
        else
        {
            Path path = Paths.get(args[0]);
            File argsFile = path.toFile();
            System.out.println(argsFile.getAbsolutePath());
            try {
                inFile = new Scanner(argsFile);
                chooser.setCurrentDirectory(argsFile);
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
            while (inFile.hasNextLine()) {
                    line = inFile.nextLine();
                    String words[] = line.split("\\s+");
                    charLength = charLength + line.length();
                    wordsCount = wordsCount + words.length;
                    System.out.println(line);
                    lineLength++;
                }
                System.out.println();
                System.out.println("The name of the file is: " + args[0]);
                System.out.println("The number of lines in the text is: " + lineLength);
                System.out.println("The words in the file is: " + wordsCount);
                System.out.println("The number of characters in the file is: " + charLength);
                inFile.close();
        }


    }
}
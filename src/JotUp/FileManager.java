package JotUp;

import java.io.*;
import java.util.Scanner;

public class FileManager {
    private static final File saveFile;
    private static final File passwordFile;
    static {
        String userHome = System.getProperty("user.home");
        String documentPath = userHome  + "\\Documents";
        saveFile = new File(documentPath, "Jottings.jt");
        passwordFile = new File(documentPath, "Password.jt");
    }


    public FileManager(){}

    public static boolean GetPasswordStatus()throws FileNotFoundException{
        // Search for saved password
        if(!passwordFile.exists()) {
            return false;
        }else{
            Scanner input = new Scanner(passwordFile);
            while(input.hasNextLine()){
                Jotup.UserName = input.nextLine();
                Jotup.UserPassword = input.nextLine();
            }
            return true;
        }
    }
    public static void Save() {
        // Saves to file upon closing document.
        try {
            Writer file = new FileWriter(saveFile);
            Writer password = new FileWriter(passwordFile);
            StringBuilder document = new StringBuilder();

            // Saving notes
            for(Jotup jotup: Jotup.Jottings){
                document.append("[Title: ").append(jotup.getTitle().concat(" \nContent: ").concat(jotup.getContent()).concat("\nDateSaved: ").concat(jotup.getDateSaved()).concat("]\n\n"));
            }
            file.write(document.toString());
            // alert that document is saved
            file.close();

            // Saving user's details
            if(!(Jotup.UserName.isBlank() || Jotup.UserPassword.isBlank())){
                String userDetails =  Jotup.UserName.concat("\n") + Jotup.UserPassword;
                password.write(userDetails);
            }
            password.close();

        } catch (IOException e) {
            // alert that document isn't saved
        }
    }
    public static void ReadFile(){

        // if file is not found it should skip
        if(!saveFile.exists()){
            return;
        }
        // else it should read the file
        try {
            Scanner input = new Scanner(saveFile);
            String title = "" ;// should get the title as found in the sample above
            StringBuilder content = new StringBuilder() ; // should get the content as found in the sample above
            String dateSaved ; // should get the dateSaved as found in the sample above
            while(input.hasNextLine()){
                String line = input.nextLine().trim();

                if(line.startsWith("[Title:")){
                    title = line.substring(7).trim();
                }else if(line.startsWith("Content:")){
                    content.append(line.substring(8).trim());
                }else if(line.startsWith("DateSaved:")){
                    dateSaved = line.substring(10).replace("]", "").trim();

                    Jotup jotup = new Jotup(title, content.toString(), dateSaved);
                    Jotup.Jottings.add(jotup);

                    // reset
                    title = "";
                    content = new StringBuilder();
                    dateSaved = "";
                }else if(!line.isBlank()){
                    // if there be any line that contains any word it should be content
                    content.append("\n").append(line);
                }

            }
        } catch (FileNotFoundException e) {
            // if there be any error just skip
        }

        // Read password file too

    }
}

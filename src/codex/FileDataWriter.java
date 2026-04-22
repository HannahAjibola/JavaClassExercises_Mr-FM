package codex;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class FileDataWriter {

    public static void writeDataToFile(String text, Path path){
        try {
            Files.write(path,text.getBytes());
        } catch (IOException e){
            System.err.println(e.getMessage());
            e.printStackTrace();
        }
    }

    public static String ReadDataFromFile(Path path) {
        try {
            return new String(Files.readAllBytes(path));
        } catch (IOException e) {
            System.err.println(e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    public static void DeleteDataFromFile(Path path){
        try {
            Files.deleteIfExists(path);
        }catch (IOException e){
            System.err.println(e.getMessage());
            e.printStackTrace();
        }
    }

    public static String UpdateDataInFile(String newText, Path path) {
        try {
            String fileContent = Files.readString(path);
            String updatedContent = fileContent + newText;
            Files.writeString(path, updatedContent);

            return FileDataWriter.ReadDataFromFile(path);
        } catch (IOException e) {
            System.err.println(e.getMessage());
            e.printStackTrace();
        }
            return null;
    }

    public static int countWords(Path path) {
        String[] words = ReadDataFromFile(path).split("[^a-zA-Z0-9]");
        return words.length;
    }
}


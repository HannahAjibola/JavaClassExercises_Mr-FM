package codex;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class FileDataWriterTest {

    @Test
    public void testCanWriteTextToFile(){
        try{
            String fileLocation = "/home/semi/IdeaProjects/JavaClassExercise/src/codex/Output/numbers.txt";
            Path path = Paths.get(fileLocation);
            String text = """
                    10,100,1000,10000""";
            FileDataWriter.writeDataToFile(text, path);
            String dataReadFromFile = Files.readString(path);
            assertEquals(text, dataReadFromFile);
        }catch (IOException exception){
            exception.printStackTrace();
        }
    }


    @Test
    public void testCanReadTextFromFile(){
        try {
            String fileLocation = "/home/semi/IdeaProjects/JavaClassExercise/src/codex/Output/numbers.txt";
            Path path = Paths.get(fileLocation);
            String text = """
                10,100,1000,10000""";

            FileDataWriter.writeDataToFile(text, path);

            String dataReadFromFile = FileDataWriter.ReadDataFromFile(path);
            assertEquals(text, dataReadFromFile);

        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    @Test
    public void testCanDeleteTextFromFile(){
        try {
            String fileLocation = "/home/semi/IdeaProjects/JavaClassExercise/src/codex/Output/numbers.txt";
            Path path = Paths.get(fileLocation);
            String text = """
                10,100,1000,10000""";

            FileDataWriter.writeDataToFile(text, path);

            FileDataWriter.DeleteDataFromFile(path);
            assertFalse(Files.exists(path));

        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    @Test
    public void testCanUpdateDataInFile(){
        try{
            String fileLocation = "/home/semi/IdeaProjects/JavaClassExercise/src/codex/Output/numbers.txt";
            Path path = Paths.get(fileLocation);

            String newText = "20,200,2000,20000";
            System.out.println(newText);

//            FileDataWriter.writeDataToFile(newText, path);
               String value = FileDataWriter.UpdateDataInFile(newText, path);

            String dataReadFromFile = Files.readString(path);
            System.out.println(dataReadFromFile);
            assertEquals(value, dataReadFromFile);

        }catch (IOException e){
            e.printStackTrace();
        }
    }

    @Test
    void countWords(){
        String fileLocation = "/home/semi/IdeaProjects/JavaClassExercise/src/codex/Output/numbers.txt";
        Path path = Path.of(fileLocation);
        int count = 7;
        assertEquals(count,FileDataWriter.countWords(path));

    }

}

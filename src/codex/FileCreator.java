package codex;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

 public class FileCreator {
    static void main(String[] args) {
        try {
            String directory = "/home/semi/IdeaProjects/JavaClassExercise/src/codex/Output";
            //  1.
            Path path = Path.of(directory,  "numbers.txt");
            System.out.println("filePath::" + path);

            //2.
            if (Files.notExists(path)) {
                Files.createFile(path);
            }
        }catch (IOException exception){
            System.err.print(exception.getMessage());
            exception.printStackTrace();
        }
    }
}

package codex;

import java.nio.file.Path;
import java.nio.file.Paths;

public class PathFinder {

    static void main(String...args){

        String fileLocation = "a/b/c";
        Path path = Paths.get(fileLocation);
//        a => root directory, c => file
//        executors

        System.out.println(path.getFileSystem());
    }
}
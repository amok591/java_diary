import java.io.IOException;
import java.nio.file.*;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Diary {
    private Path directory;

    public Diary(Path path) {
        setDirectory(path);
    }

    public Diary() {
        this(Paths.get("F:\\java diary"));
    }

    public Path getDirectory() {
        return directory;
    }

    public void setDirectory(Path directory) {
        this.directory = directory;
    }

    public void addRecord(String name, String text) {
        try {
            String filename = name + ".txt";
            Path filePath = directory.resolve(filename);

            Files.createDirectories(directory);

            String entry =
                    "Date:" + LocalDateTime.now().toString() + System.lineSeparator()
                            + "----------------------" + System.lineSeparator()
                            + text;

            Files.writeString(
                    filePath,
                    entry,
                    java.nio.file.StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND

            );
        } catch (IOException e) {
            System.err.println("Failed attempt to find file" + e.getMessage());
        }
    }

    public void readRecord(String path) {
        try {
            Path pathToFile = Paths.get(path);
            String content = Files.readString(pathToFile);
            System.out.println(content);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void editRecord(String fullPath, String newRecord) {
        try {
            Path path = Paths.get(fullPath);


            if (!Files.exists(path)) {
                System.out.println("There is no file on this path");
                return;
            }

            String entry =
                    "Date:" + LocalDateTime.now().toString() + System.lineSeparator()
                            + "----------------------" + System.lineSeparator()
                            + newRecord;

            Files.writeString(
                    path,
                    entry);

            System.out.println("File " + fullPath + " was sucсesfully edited");

        } catch (IOException e) {
            System.err.println("Failed attempt to find file" + e.getMessage());
        }
    }

    public List<Path> listFiles(){
        try(Stream<Path> stream = Files.list(directory)){

            List<Path> files = stream
                    .filter(Files::isRegularFile)
                    .collect(Collectors.toList());

            if(files.isEmpty()){
                System.out.println("No records found.");
            } else {
                for(int i = 0; i < files.size(); i++){
                    System.out.println((i + 1) + ". " + files.get(i).getFileName());
                }
            }
            return files;
        }catch(IOException e){
            e.printStackTrace();
            return List.of();
        }
    }

    public void deleteRecord(String fullPath) {
        try {
            Path path = Paths.get(fullPath);
            boolean deleted = Files.deleteIfExists(path);

            if (deleted) {
                System.out.println("File " + fullPath + " was sucсesfully deleted");
            } else {
                System.out.println("There is no file on this path");
            }
        } catch (IOException e) {
            System.err.println("Failed attempt to find file" + e.getMessage());
        }
    }
}
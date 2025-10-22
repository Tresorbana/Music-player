import java.io.File;

public class Song {
    private String name;
    private File file;

    public Song(File file) {
        this.file = file;
        this.name = file.getName();
    }

    public String getName() {
        return name;
    }

    public File getFile() {
        return file;
    }

    @Override
    public String toString() {
        return name;
    }
}

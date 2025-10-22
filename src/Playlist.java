import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Playlist {
 private List<File> songs = new ArrayList<>();

 public Playlist(String folderPath) {
  File folder = new File(folderPath);
  if (folder.exists() && folder.isDirectory()) {
   File[] files = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(".wav"));
   if (files != null) {
    for (File f : files) {
     songs.add(f);
    }
   }
  }
 }

 public List<File> getSongs() {
  return songs;
 }

 public void listSongs() {
  if (songs.isEmpty()) {
   System.out.println("No songs found.");
   return;
  }
  System.out.println("Playlist:");
  for (int i = 0; i < songs.size(); i++) {
   System.out.println((i + 1) + ". " + songs.get(i).getName());
  }
 }
}

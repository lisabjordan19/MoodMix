package moodmix;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.PrintWriter;
import java.io.IOException;

public class FileIO {

	//Read songs from a file
		public static void loadSongs(String fileName, SongLibrary library) {
			try (Scanner input = new Scanner(new File(fileName))){
				while (input.hasNextLine()) {
					String line = input.nextLine();
					String[] data = line.split(",", -1);
					if (data.length == 4) {
						
						String title = data[0].trim();
						String artist = data[1].trim();
						String genre = data[2].trim();
						String mood = data[3].trim();
						
						Song song = new Song(title, artist, genre, mood);
						
						library.addSong(song);
					} else {
						System.out.println("Invalid song data: " + line);
					}
				}
		} catch (FileNotFoundException e) {
			System.out.println("Song file not found.");
		}
	}
		public static void exportPlaylist(String fileName, Playlist playlist) {
			try (PrintWriter output = new PrintWriter(fileName)){
				
				output.println("Playlist: " + playlist.getName());
				output.println();
				
				for (Song song : playlist.getSongs()) {
					output.println(song);
				}
				output.println();
				output.println("Total Songs: " + playlist.getSongCount());
				
				System.out.println("Playlist exported successfully!");
			} catch (IOException e) {
				System.out.println("Error exporting playlist.");
			}
		}
}

package moodmix;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.PrintWriter;
import java.io.IOException;

public class FileIO {

	//Read songs from a file
		public static void loadSongs(String fileName, SongLibrary library) {
			loadSongs(fileName, library, false);
		}
		
		public static void loadSongs(String fileName, SongLibrary library, boolean autoClassify) {
			try (Scanner input = new Scanner(new File(fileName))){
				while (input.hasNextLine()) {
					String line = input.nextLine();
					
					
					//Skip empty lines and CSV headers
					if (line.trim().isEmpty()
							|| line.trim().toLowerCase().startsWith("title,artist,")) {
						continue;
					}
					String[] data = line.split(
							",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);
					
					for (int i = 0; i < data.length; i++) {
						
						data[i] = data[i].trim();
						
						if (data[i].length() >= 2
								&& data[i].startsWith("\"")
								&& data[i].endsWith("\"")) {
							
							data[i] = data[i].substring(1, data[i].length() -1);
							data[i] = data[i].replace("\"\"", "\"");
						}
					}
					if (data.length >= 3 && data.length <= 6) {
						
						String title = data[0].trim();
						String artist = data[1].trim();
						String genre = data[2].trim();
						
						String mood = "Unlabeled";
						
						if (data.length >= 4 && !data[3].trim().isEmpty()) {
							mood = data[3].trim();
						}
						
						Song song = new Song(title, artist, genre, mood);
						
						if (data.length >= 5) {
							try {
								song.setRating(Integer.parseInt(data[4].trim()));
							} catch (NumberFormatException e) {
								song.setRating(0);
							}
						}
						if (data.length == 6) {
							song.setAlbum(data[5].trim());
						}
						
					//Automatically classify unlabeled imported songs
					if (autoClassify &&
							(song.getMood().equalsIgnoreCase("Unlabeled") ||
									song.getMood().trim().isEmpty())) {
						
						String suggestedMood = MoodClassifier.classifyMood(song);
						
						song.setMood(suggestedMood);
					}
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
	//Save updated music library
		public static void saveSongs(String fileName, SongLibrary library) {
			
			try (PrintWriter output = new PrintWriter(fileName)){
				
				for (Song song : library.getSongs()) {
					
					output.println(escapeCSV(song.getTitle()) + ","
							+ escapeCSV(song.getArtist()) + ","
							+ escapeCSV(song.getGenre()) + ","
							+ escapeCSV(song.getMood()) + ","
							+ song.getRating() + ","
							+ escapeCSV(song.getAlbum()));
				}
				
				if (output.checkError()) {
					System.out.println("Error saving music library.");
				} else {
					System.out.println("Music library saved successfully!");
				}
			} catch (IOException e) {
				System.out.println("Error saving music library.");
			}
		}
		private static String escapeCSV(String value) {
			
			return "\"" + value.replace("\"", "\"\"") + "\"";
		}
}

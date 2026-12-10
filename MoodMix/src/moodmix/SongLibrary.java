package moodmix;

import java.util.ArrayList;

public class SongLibrary {

	private ArrayList<Song> songs;
	
	//Default constructor
	public SongLibrary() {
		songs = new ArrayList<Song>();
	}
	//Add a song to the library
	public void addSong(Song song) {
		
		for (Song existingSong : songs) {
			
			if(existingSong.getTitle().equalsIgnoreCase(song.getTitle())
					&& existingSong.getArtist().equalsIgnoreCase(song.getArtist())) {
				
				System.out.println("Duplicate song skipped: "
						+ song.getTitle());
				
				return;
			}
		}
		
		songs.add(song);
	}
	// Remove  a song from the library
	public void removeSong(Song song) {
		songs.remove(song);
	}
	//Display all songs in the library
	public void displaySongs() {
		for (Song song : songs) {
			System.out.println(song);
		}
	}
	//Return the number of songs
	public int getSongCount() {
		return songs.size();
	}
	public ArrayList<Song> filterByMood(String mood){
		ArrayList<Song> results = new ArrayList<>();
		
		for (Song song : songs) {
			if(song.getMood().equalsIgnoreCase(mood)) {
				results.add(song);
			}
		}
		return results;
	}
	//Filter songs by genre
	public ArrayList<Song> filterByGenre(String genre) {
		ArrayList<Song> results = new ArrayList<>();
		
		for (Song song : songs) {
			if (song.getGenre ().equalsIgnoreCase(genre)) {
				results.add(song);
			}
		}
		return results;
	}
	//Filter songs by both mood and genre
	public ArrayList<Song> filterByMoodAndGenre(String mood, String genre) {
		ArrayList<Song> results = new ArrayList<>();
	
	
	for (Song song : songs) {
		if(song.getMood().equalsIgnoreCase(mood)
				&& song.getGenre().equalsIgnoreCase(genre)) {
			results.add(song);
		}
	}
	return results;
	}
	//Search for songs by title
	public ArrayList<Song> searchByTitle(String title){
		ArrayList<Song> results = new ArrayList<>();
		
		for (Song song : songs) {
			if (song.getTitle().toLowerCase().contains(title.toLowerCase())) {
				results.add(song);
			}
		}
		return results;
	}	
	//Search for songs by artist
	public ArrayList<Song> searchByArtist(String artist) {
		ArrayList<Song> results = new ArrayList<>();
		
		for (Song song : songs) {
			if(song.getArtist().toLowerCase().contains(artist.toLowerCase())) {
				results.add(song);
			}
		}
		return results;
	}
//Return all songs in the library
public ArrayList<Song> getSongs() {
	return new ArrayList<>(songs);
	}
}


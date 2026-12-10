package moodmix;

import java.util.ArrayList;
import java.util.Collections;
	
public class Playlist {
	
	private String name;
	private ArrayList<Song> songs;
	
	//Parameterized constructor
	public Playlist(String name) {
		this.name = name;
		songs = new ArrayList<>();
	}
	
	//Getters
	public String getName() {
		return name;
	}
	
	public ArrayList<Song> getSongs(){
		return new ArrayList<>(songs);
	}
	//Remove a song from the playlist
	public void removeSong(Song song) {
		songs.remove(song);
	}
	//Return the number of songs in the playlist
	public int getSongCount() {
		return songs.size();
	}
	//Display playlist name and songs
	public void displayPlaylist() {
		System.out.println("Playlist: " + name);
		
		for (Song song : songs) {
			System.out.println(song);
		}
		System.out.println("Total songs: " + getSongCount());
	}
	//Shuffle the playlist
	public void shufflePlaylist() {
		Collections.shuffle(songs);
	}
	//Add an individual song
	public void addSong(Song song) {
		if(song !=null) {
			songs.add(song);
		}
	}
	//Add multiple songs
	public void addSongs(ArrayList<Song> selectedSongs) {
		for (Song song : selectedSongs) {
			addSong(song);
		}
	}
	//Shuffle playlist songs
	public void shuffle() {
		Collections.shuffle(songs);
	}
}

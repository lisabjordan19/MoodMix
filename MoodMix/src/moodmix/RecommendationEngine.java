package moodmix;

import java.util.ArrayList;

public class RecommendationEngine {

	private SongLibrary personalLibrary;
	private SongLibrary recommendationLibrary;
	
	//Parameterized constructor
	public RecommendationEngine(SongLibrary personalLibrary,
			SongLibrary recommendationLibrary) {
		
		this.personalLibrary = personalLibrary;
		this.recommendationLibrary = recommendationLibrary;
	}
	//Check if a song is already in the personal library
	private boolean isAlreadyInLibrary(Song recommendedSong) {
		
		for (Song song : personalLibrary.getSongs()) {
			if (song.getTitle().equalsIgnoreCase(recommendedSong.getTitle())
					&& song.getArtist().equalsIgnoreCase(recommendedSong.getArtist())) {
				return true;
			}
		}
		return false;
	}
	// Recommend new songs based on mood
	public ArrayList<Song> recommendByMood(String mood) {
		
		ArrayList<Song> results = new ArrayList<>();
		
		for (Song song : recommendationLibrary.filterByMood(mood)) {
			if (!isAlreadyInLibrary(song)) {
				results.add(song);
			}
		}
		return results;
	}
	//Recommend new songs based on genre
	public ArrayList<Song> recommendByGenre(String genre) {
		
		ArrayList<Song> results = new ArrayList<>();
		
		for (Song song : recommendationLibrary.filterByGenre(genre)) {
			if (!isAlreadyInLibrary(song)) {
				results.add(song);
			}
		}
		return results;
	}
	//Recommend new songs based on mood and genre
	public ArrayList<Song> recommendByMoodAndGenre(String mood, String genre) {
		
		ArrayList<Song> results = new ArrayList<>();
		
		for (Song song : recommendationLibrary.filterByMoodAndGenre(mood, genre)) {
			if (!isAlreadyInLibrary(song)) {
				results.add(song);
			}
		}
		return results;
	}
}

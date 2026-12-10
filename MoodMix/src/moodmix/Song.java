package moodmix;

public class Song {

	private String title;
	private String artist;
	private String genre;
	private String mood;
	private int rating;
	private String album;
	
	//Default constructor
	public Song() {
		title = "";
		artist = "";
		genre = "";
		mood = "";
	    rating = 0;
		album = "Unknown";
	}
	//Parameterized constructor
	public Song(String title, String artist, String genre, String mood) {
		this.title = title;
		this.artist = artist;
		this.genre = genre;
		this.mood = mood;
		this.rating = 0;
		this.album = "Unknown";
	}
	// Getters
	public String getTitle() {
		return title;
	}
	public String getArtist() {
		return artist;
	}
	public String getGenre() {
		return genre;
	}
	public String getMood() {
		return mood;
	}
	public int getRating() {
		return rating;
	}
	public String getAlbum() {
		return album;
	}
	// Setters
	public void setTitle(String title) {
		if (Validation.isValidString(title)) {
			this.title = title;
		} else {
			System.out.println("Invalid song title.");
		}
}

	public void setArtist(String artist) {
		if (Validation.isValidString(artist)) {
			this.artist = artist;
		} else {
			System.out.println("Invalid artist.");
		}
}

	public void setGenre(String genre) {
		if (Validation.isValidString(genre)) {
			this.genre = genre;
		} else {
			System.out.println("Invalid genre.");
		}
}

	public void setMood(String mood) {
		if (Validation.isValidString(mood)) {
			this.mood = mood;
		} else {
			this.mood = "Unlabeled";
		}
}
	public void setRating(int rating) {
		
		if (rating >= 0 && rating <= 5) {
			this.rating = rating;
		} else {
			System.out.println("Invalid rating.");
		}
	}
	public void setAlbum(String album) {
		
		if (Validation.isValidString(album)) {
			this.album = album;
		} else {
			this.album = "Unknown";
		}
	}
	//toString method
	@Override
	public String toString() {
		return title + " by " + artist
				+ " | Genre: " + genre
				+ " | Mood: " + mood
				+ " | Rating: " + rating + "/5";
	}
}



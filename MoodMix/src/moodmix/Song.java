package moodmix;

public class Song {

	private String title;
	private String artist;
	private String genre;
	private String mood;
	//Default constructor
	public Song() {
		title = "";
		artist = "";
		genre = "";
		mood = "";
	}
	//Parameterized constructor
	public Song(String title, String artist, String genre, String mood) {
		this.title = title;
		this.artist = artist;
		this.genre = genre;
		this.mood = mood;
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
			System.out.println("Inavlid mood.");
		}
}
	//toString method
	@Override
	public String toString() {
		return title + " by " + artist
				+ " | Genre: " + genre
				+ " | Mood: " + mood;
	}
}



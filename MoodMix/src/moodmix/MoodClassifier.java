package moodmix;

import java.util.HashMap;

public class MoodClassifier {

	public static String classifyMood(Song song) {
		
		String title = song.getTitle().toLowerCase();
		String artist = song.getArtist().toLowerCase();
		String album = song.getAlbum().toLowerCase();
		
		HashMap<String, Integer> scores = new HashMap<>();
		
		scores.put("Happy", 0);
		scores.put("Sad", 0);
		scores.put("Energetic", 0);
		scores.put("Chill", 0);
		scores.put("Romantic", 0);
		scores.put("Dark", 0);
		
	//Analyze song title
	if (title.contains("sad") ||
		title.contains("cry") ||
		title.contains("heartbreak") ||
		title.contains("lonely") ||
		title.contains("miss you") ||
		title.contains("tears") ||
		title.contains("ghost")) {
		
		scores.put("Sad", scores.get("Sad") + 5);
	}
	if (title.contains("love") ||
		title.contains("kiss") ||
		title.contains("baby") ||
		title.contains("forever")) {
		
		scores.put("Romantic", scores.get("Romantic") + 5);
	}
	if (title.contains("dance") ||
		title.contains("party") ||
		title.contains("stronger") ||
		title.contains("power")) {
		
		scores.put("Energetic", scores.get("Energetic") + 5);
	}
	if (title.contains("happy") ||
		title.contains("smile") ||
		title.contains("sunshine") ||
		title.contains("good day")) {
		
		scores.put("Happy", scores.get("Happy") + 5);
	}
	if (title.contains("dream") ||
		title.contains("slow") ||
		title.contains("peace") ||
		title.contains("breeze")) {
		
		scores.put("Chill", scores.get("Chill") + 5);
	}
	if (title.contains("dark") ||
		title.contains("devil") ||
		title.contains("evil") ||
		title.contains("nightmare")) {
		
		scores.put("Dark", scores.get("Dark") +5);
	}
	
	//Analyze artist
	if (artist.equals("lana del rey") ||
		artist.equals("olivia rodrigo") ||
		artist.equals("billie eilish") ||
		artist.equals("lorde")) {
		
		scores.put("Sad", scores.get("Sad") + 2);
	}
	if (artist.equals("don toliver") ||
		artist.equals("drake") ||
		artist.equals("frank ocean") ||
		artist.equals("sza")) {
		
		scores.put("Chill", scores.get("Chill") + 2);
	}
	if (artist.equals("justin bieber") ||
		artist.equals("bruno mars")) {
		
		scores.put("Romantic", scores.get("Romantic") + 2);
	}
	if (artist.equals("blink-182") ||
		artist.equals("the killers")) {
		
		scores.put("Energetic", scores.get("Energetic") +2);
	}
	if (artist.equals("the weeknd") ||
		artist.equals("the neighbourhood") ||
		artist.equals("suicide")) {
		
		scores.put("Dark", scores.get("Dark") +2);
	}
	if (artist.equals("post malone") ||
		artist.equals("karol g")) {
		
		scores.put("Happy", scores.get("Happy") + 2);
	}
	
	//Analyzes album
	if (album.contains("heartbreak") ||
		album.equals("born to die") ||
		album.equals("sour") ||
		album.equals("my dear melancholy") ||
		album.equals("blonde")) {
		
		scores.put("Sad", scores.get("Sad") + 3);
	}
	if (album.equals("enema of the state") ||
		album.equals("take off your pants and jacket") ||
		album.equals("brat") ||
		album.equals("hot fuss")) {
		
		scores.put("Energetic", scores.get("Energetic") + 3);
	}
	if (album.equals("life of a don") ||
		album.equals("heaven or hell") ||
		album.equals("channel orange") ||
		album.equals("more life")) {
		
		scores.put("Chill", scores.get("Chill") + 3);
	}
	if (album.equals("lover") ||
		album.equals("journals") ||
		album.equals("purpose")) {
		
		scores.put("Romantic", scores.get("Romantic") + 3);
	}
	if (album.equals("after hours") ||
		album.equals("beauty behind the madness") ||
		album.equals("a way of life")) {
		
		scores.put("Dark", scores.get("Dark") + 3);
	}
	if (album.equals("fine line") ||
		album.equals("future nostalgia")) {
		
		scores.put("Happy", scores.get("Happy") + 3);
	}
	
	//Determine the mood with the highest score
	
	String bestMood = "Unlabeled";
	int highestScore = 0;
	boolean tie = false;
	
	for (String mood : scores.keySet()) {
		
		int currentScore = scores.get(mood);
		
		if (currentScore > highestScore) {
			
			highestScore = currentScore;
			bestMood = mood;
			tie = false;
		} else if (currentScore == highestScore && 
				currentScore > 0) {
			
			tie = true;
		}
	}
	
	//Handle ties and unrecognized songs
	
	if (tie || highestScore == 0) {
		return "Unlabeled";
	}
	return bestMood;
	}
}

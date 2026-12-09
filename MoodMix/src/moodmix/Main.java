package moodmix;

public class Main {

	public static void main(String[] args) {
		SongLibrary library = new SongLibrary();
		
		//Import songs from file
		FileIO.loadSongs("songs.txt", library);
	
		//Create and load recommendation library
		SongLibrary recommendationLibrary = new SongLibrary();
		
		FileIO.loadSongs("recommendations.txt", recommendationLibrary);
		
		//Create recommendation engine
		RecommendationEngine engine = new RecommendationEngine(library, recommendationLibrary);

	//Display all songs
		System.out.println("All Songs:");
		library.displaySongs();
		
	//Display total number of songs
		System.out.println("\nTotal Songs: " 
				 + library.getSongCount());
	
	//Test mood filtering
	System.out.println("\nSad Songs:");
	
	for (Song song : library.filterByMood("Sad")) {
		System.out.println(song);
	}
	//Test genre filtering
	System.out.println("\nPop Songs");
	
	for (Song song : library.filterByGenre("Pop")) {
		System.out.println(song);
	}
	//Test mood and genre filtering
	System.out.println("\nSad Pop Songs:");
	
	for (Song song : library.filterByMoodAndGenre("Sad", "Pop")) {
		System.out.println(song);
	}
	//Test searching by title
	System.out.println("\nTitle Search:");
	
	for (Song song : library.searchByTitle("Iris")) {
		System.out.println(song);
	}
	//Test searching by artist
	System.out.println("\nArtist Search: ");
	
	for (Song song : library.searchByArtist("Billie")) {
		System.out.println(song);
	}
	//Test recommendations by mood
	System.out.println("\nRecommended Sad Songs:");
	
	for (Song song : engine.recommendByMood("Sad")) {
		System.out.println(song);
	}
	//Test recommendations by genre
	System.out.println("\nRecommended R&B Songs:");
	
	for (Song song : engine.recommendByGenre("R&B")) {
		System.out.println(song);
	}
	//Test recommendations by mood and genre
	System.out.println("\nRecommended Happy Pop Songs:");
	
	for (Song song : engine.recommendByMoodAndGenre("Happy", "Pop")) {
		System.out.println(song);
	}
	//Test playlist creation
	System.out.println("\nPersonalized Playlist:");
	
	Playlist sadPlaylist = new Playlist("Heartbreak Mix");
	
	sadPlaylist.addSongs(library.filterByMood("Sad"));
	
	sadPlaylist.displayPlaylist();
	
	//Test mood and genre playlist
	System.out.println("\nMood and Genre Playlist:");
	
	Playlist popPlaylist = new Playlist("Sad Pop Mix");
	
	popPlaylist.addSongs(library.filterByMoodAndGenre("Sad", "Pop"));
	
	popPlaylist.displayPlaylist();
	
	//Test playlist exporting
	FileIO.exportPlaylist("HeartbreakMix.txt", sadPlaylist);
}
}

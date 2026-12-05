package moodmix;

public class Main {

	public static void main(String[] args) {
		SongLibrary library = new SongLibrary();
		
		library.addSong(new Song("Iris", "The Goo Goo Dolls", "Rock", "Sad"));
		
		library.addSong(new Song("360", "Charli xcx", "Pop", "Energetic"));
		
		library.addSong(new Song("Wildflower", "Billie Eilish", "Pop", "Sad"));
		
		library.addSong(new Song("Good days", "SZA", "R&B", "Chill"));
		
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
}
}

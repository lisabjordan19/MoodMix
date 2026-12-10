package moodmix;

public class MoodClassifierTest {

	public static void main(String[] args) {
		
		Song song1 = new Song ();
		song1.setTitle("Heartless");
		song1.setArtist("Kanye West");
		song1.setAlbum("808s & Heartbreak");
		
		Song song2 = new Song();
		song2.setTitle("I Miss You");
		song2.setArtist("blink-182");
		song2.setAlbum("blink-182");
		
		Song song3 = new Song();
		song3.setTitle("Stronger");
		song3.setArtist("Kanye West");
		song3.setAlbum("Graduation");
		
		Song song4 = new Song();
		song4.setTitle("Born to Die");
		song4.setArtist("Lana Del Rey");
		song4.setAlbum("Born to Die");
		
		Song song5 = new Song();
		song5.setTitle("Example");
		song5.setArtist("Uknown Artist");
		song5.setAlbum("Unknown Album");
		
		Song song6 = new Song();
		song6.setTitle("Love and tears");
		song6.setArtist("Uknown Artist");
		song6.setAlbum("Unknown Album");
		
		Song[] songs = {
			song1, song2, song3,
			song4, song5, song6
		};
		
		for (Song song : songs) {
			
			System.out.println(song.getTitle() + ": " + 
			MoodClassifier.classifyMood(song));
		}
	}

}

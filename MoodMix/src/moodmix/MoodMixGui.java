package moodmix;

import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;
import java.io.File;
import javax.swing.table.DefaultTableCellRenderer;

public class MoodMixGui extends JFrame {

	private JComboBox<String> moodBox;
	private JComboBox<String> genreBox;
	private JTextField searchField;
	private JTable songTable;
	private DefaultTableModel tableModel;
	private SongLibrary library;
	private SongLibrary recommendationLibrary;
	private RecommendationEngine engine;
	private JButton libraryButton;
	private JButton recommendButton;
	private JButton playlistButton;
	private JButton shuffleButton;
	private JButton importButton;
	private JButton exportButton;
	private Playlist currentPlaylist;
	private JLabel songCountLabel;
	private JLabel sectionLabel;
	private JButton editMoodButton;
	private JButton rateSongButton;
	private JButton editAlbumButton;
	private JButton suggestMoodButton;
		
	//Constructor
	public MoodMixGui() {
		
		setTitle("MoodMix");
		setSize(900, 600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		
		getContentPane().setBackground(new Color(18, 18, 18));
		
		setLayout(new BorderLayout());
		
		//Create header panel
		JPanel headerPanel = new JPanel();
		
		headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
		
		headerPanel.setBackground(new Color(18, 18, 18));
		
		headerPanel.setBorder(
				BorderFactory.createEmptyBorder(25, 30, 20, 30));
		
		//Application title
		JLabel titleLabel = new JLabel("MoodMix");
		titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		titleLabel.setFont(new Font("SansSerif", Font.BOLD, 36));
		titleLabel.setForeground(Color.WHITE);
		
		//Application subtitle
		JLabel subtitleLabel = new JLabel("Your music. Your mood.");
		subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
		subtitleLabel.setForeground(new Color(180, 165, 210));
		
		headerPanel.add(titleLabel);
		headerPanel.add(Box.createVerticalStrut(5));
		headerPanel.add(subtitleLabel);
		add(headerPanel, BorderLayout.NORTH);
	
		//Create control panel
		JPanel controlPanel = new JPanel();
		
		controlPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 15));
		
		controlPanel.setBackground(new Color(30, 30, 30));
		
		//Mood selection
		JLabel moodLabel = new JLabel("Mood:");
		moodLabel.setForeground(Color.WHITE);
		
		String[] moods = {
				"All", "Happy", "Sad", "Energetic",
				"Chill", "Romantic", "Dark"
		};
		
		moodBox = new JComboBox<>(moods);
		
		//Genre selection
		JLabel genreLabel = new JLabel("Genre:");
		genreLabel.setForeground(Color.WHITE);
		
		String[] genres = {
				"All", "Pop", "Rock",  "R&B",
				"Alternative", "Hip-Hop", "Country"
		};
		
		genreBox = new JComboBox<>(genres);
		
		//Search field
		JLabel searchLabel = new JLabel("Search:");
		searchLabel.setForeground(Color.WHITE);
		
		searchField = new JTextField(15);
		
		controlPanel.add(moodLabel);
		controlPanel.add(moodBox);
		
		controlPanel.add(genreLabel);
		controlPanel.add(genreBox);
		
		controlPanel.add(searchLabel);
		controlPanel.add(searchField);
		
		headerPanel.add(Box.createVerticalStrut(20));
		headerPanel.add(controlPanel);
		
		//Create song counter
		songCountLabel = new JLabel("0 songs");
		
		songCountLabel .setForeground(new Color(180, 160, 220));
		
		songCountLabel.setFont(
				new Font("SanSerif", Font.PLAIN, 13));
		
		songCountLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		headerPanel.add(Box.createVerticalStrut(10));
		
		headerPanel.add(songCountLabel);
		
		//Create section heading
		sectionLabel = new JLabel("My library");
		
		sectionLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
		
		sectionLabel.setForeground(Color.WHITE);
		
		sectionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		headerPanel.add(Box.createVerticalStrut(15));
		
		headerPanel.add(sectionLabel);
		
		//Create song table
		String[] columns = {"Title", "Artist", "Genre", "Mood", "Rating", "Album"};
		
		tableModel = new DefaultTableModel(columns, 0) {
			
			@Override
			public Class<?> getColumnClass(int column) {
				
				if (column == 4) {
					return Integer.class;
				}
				
				return String.class;
			}
		};
		
		songTable = new JTable(tableModel);
		
		DefaultTableCellRenderer centerRenderer =
				new DefaultTableCellRenderer();
		
		centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
		
		songTable.getColumnModel().getColumn(4)
				.setCellRenderer(centerRenderer);
		
		//Customize column widths
		songTable.getColumnModel().getColumn(0).setPreferredWidth(200);
		songTable.getColumnModel().getColumn(1).setPreferredWidth(170);
		songTable.getColumnModel().getColumn(2).setPreferredWidth(90);
		songTable.getColumnModel().getColumn(3).setPreferredWidth(100);
		songTable.getColumnModel().getColumn(4).setPreferredWidth(60);
		songTable.getColumnModel().getColumn(5).setPreferredWidth(250);
		
		songTable.setRowHeight(32);
		songTable.getTableHeader().setReorderingAllowed(false);
	
		songTable.setSelectionBackground(new Color(100, 65, 165));
		songTable.setSelectionForeground(Color.WHITE);
		
		songTable .setAutoCreateRowSorter(true);
		songTable.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		songTable.setDefaultEditor(Object.class, null);
		
		//Style song table
		songTable.setBackground(new Color(30, 30, 30));
		songTable.setForeground(Color.WHITE);
		
		songTable.setFont(new Font("SansSerif", Font.PLAIN, 14));
		
		songTable.setRowHeight(35);
		
		songTable.setGridColor(new Color(100, 80, 140));
		
		songTable.setSelectionForeground(Color.WHITE);
		
		//Style table headers
		songTable.getTableHeader().setBackground(
				new Color(45, 45, 45));
		songTable.getTableHeader().setForeground(Color.WHITE);
		
		songTable.getTableHeader().setFont(
				new Font("SansSerif", Font.BOLD, 14));
		
		songTable.getTableHeader().setReorderingAllowed(false);
		
		//Create scroll pane
		JScrollPane scrollPane = new JScrollPane(songTable);
		
		scrollPane.getViewport().setBackground(
				new Color(30, 30, 30));
		
		scrollPane.setBorder(
				BorderFactory.createEmptyBorder(15, 30, 15, 30));
		
		scrollPane.setBackground(new Color(18, 18, 18));
		
		add(scrollPane, BorderLayout.CENTER);
		
		//Initialize music libraries
		library = new SongLibrary();
		recommendationLibrary = new SongLibrary();
		
		//Import music files
		FileIO.loadSongs("songs.txt", library);
		
		FileIO.loadSongs("recommendations.txt", recommendationLibrary);
		
		//Initialize recommendation engine
		engine = new RecommendationEngine(
				library, recommendationLibrary);
		
		updateTable(library.getSongs());
		
		//Dropdown event listeners
		moodBox.addActionListener(e -> filterSongs());
		genreBox.addActionListener(e -> filterSongs());
		
		//Search field event listener
		searchField.getDocument().addDocumentListener(new DocumentListener() {
		
		@Override
		public void insertUpdate(DocumentEvent e) {
			filterSongs();
		}
		@Override
		public void removeUpdate(DocumentEvent e) {
			filterSongs();
		}
		@Override
		public void changedUpdate(DocumentEvent e) {
			filterSongs();
		}
	});
		
		//Create button panel
		JPanel buttonPanel = new JPanel();
		
		buttonPanel.setLayout(
				new FlowLayout(FlowLayout.CENTER, 10, 15));
		buttonPanel.setBackground(new Color(18, 18, 18));
		
		//Create action buttons
		libraryButton = new JButton("My Library");
		recommendButton = new JButton("Discover");
		playlistButton = new JButton("Create Playlist");
		shuffleButton = new JButton("Shuffle");
		importButton = new JButton("Import");
		exportButton = new JButton("Export");
		editMoodButton = new JButton("Edit Mood");
		rateSongButton = new JButton("Rate Song");
		editAlbumButton = new JButton("Edit Album");
		suggestMoodButton = new JButton("Suggest Mood");
		
		//Style buttons
		JButton[] buttons = {
				libraryButton,
				recommendButton,
				playlistButton,
				shuffleButton,
				importButton,
				exportButton,
				editMoodButton,
				rateSongButton,
				editAlbumButton,
				suggestMoodButton
		};
		for (JButton button : buttons) {
			button.setBackground(new Color(100,80,140));
			button.setForeground(Color.WHITE);
			button.setFont(new Font("SansSerif", Font.BOLD, 13));
			button.setFocusPainted(false);
			button.setOpaque(true);
			button.setBorderPainted(false);
			buttonPanel.add(button);
		}
		add(buttonPanel, BorderLayout.SOUTH);
		
		suggestMoodButton.addActionListener(e -> suggestMood());
		
	//My library button action
	libraryButton.addActionListener(e -> {
		sectionLabel.setText("My Library");
		moodBox.setSelectedItem("All");
		genreBox.setSelectedItem("All");
		searchField.setText("");
		
		updateTable(library.getSongs());
	});
	
	//Discover button action
	recommendButton.addActionListener(e -> {
		sectionLabel.setText("Discover New Music");
		String mood = (String) moodBox.getSelectedItem();
		String genre = (String) genreBox.getSelectedItem();
		
		ArrayList<Song> results;
		
		if (mood.equals("All") && genre.equals("All")) {
			results = recommendationLibrary.getSongs();
		}
		else if (mood.equals("All")) {
			results = engine.recommendByGenre(genre);
		}
		else if (genre.equals("All")) {
			results = engine.recommendByMood(mood);
		}
		else {
			results = engine.recommendByMoodAndGenre(mood, genre);
		}
		updateTable(results);
	});
	
	//Create  Playlist button action
	playlistButton.addActionListener(e -> {
		
		String[] options = {
				"All Displayed Songs",
				"Selected Songs"
		};
		
		int choice = JOptionPane.showOptionDialog(
				this,
				"How would you like to create your playlist?",
				"Create Playlist",
				JOptionPane.DEFAULT_OPTION,
				JOptionPane.QUESTION_MESSAGE,
				null,
				options,
				options[0]
	);
		if (choice == -1) {
			return;
		}
		
		int[] selectedRows = songTable.getSelectedRows();
		
		if (choice == 1 && selectedRows.length == 0) {
			JOptionPane.showMessageDialog(this, 
					"Please select at least one song.");
			return;
		}
		
		if (tableModel.getRowCount() == 0) {
			JOptionPane.showMessageDialog(this, 
					"No songs available.");
			return;
		}
		String name = JOptionPane.showInputDialog(this,
				"Enter playlist name:");
		
		if (name != null && !name.trim().isEmpty()) {
			
			currentPlaylist = new Playlist(name.trim());
			
			for (int i = 0; i < songTable.getRowCount(); i++) {
				if (choice == 0 || songTable.isRowSelected(i)) {
					
					String title = songTable.getValueAt(i, 0).toString();
					String artist = songTable.getValueAt(i, 1).toString();
					String genre = songTable.getValueAt(i, 2).toString();
					String mood = songTable.getValueAt(i, 3).toString();
					int rating = (Integer) songTable.getValueAt(i, 4);	
					String album = songTable.getValueAt(i, 5).toString();
					
					Song song = new Song(title, artist, genre, mood);
				
					song.setRating(rating);
					song.setAlbum(album);
					
					currentPlaylist.addSong(song);
				}
			}
			
			sectionLabel.setText(name);
			updateTable(currentPlaylist.getSongs());
			
			JOptionPane.showMessageDialog(this,
					"Playlist created: " + name);
		}
	});
	//Shuffle button action
	shuffleButton.addActionListener(e -> {
		
		if (currentPlaylist == null) {
			JOptionPane.showMessageDialog(this, "Please create a playlist first");
		}
		else {
			songTable.getRowSorter().setSortKeys(null);
		
			currentPlaylist.shuffle();
			
			updateTable(currentPlaylist.getSongs());
		
			sectionLabel.setText(currentPlaylist.getName() + " - Shuffled");
			
			JOptionPane.showMessageDialog(this, "Playlist shuffled!");
		}
	});
	
	//Import button action
	importButton.addActionListener(e -> {
		
		JFileChooser fileChooser = new JFileChooser();
		
		int result = fileChooser.showOpenDialog(this);
		
		if (result == JFileChooser.APPROVE_OPTION) {
			
			File selectedFile = fileChooser.getSelectedFile();
			
			FileIO.loadSongs(selectedFile.getAbsolutePath(), library, true);
			
			FileIO.saveSongs("songs.txt", library);
			
			moodBox.setSelectedItem("All");
			genreBox.setSelectedItem("All");
			searchField.setText("");
			
			updateTable(library.getSongs());
		}
	});
	
	//Export button action
	exportButton.addActionListener(e -> {
		
		if (currentPlaylist == null) {
			JOptionPane.showMessageDialog(this, 
					"Please create a playlist first.");
		}
		else {
			JFileChooser fileChooser = new JFileChooser();
			
			fileChooser.setSelectedFile(
					new File(currentPlaylist.getName() + ".txt"));
		
			int result = fileChooser.showSaveDialog(this);
			
			if (result == JFileChooser.APPROVE_OPTION) {
				
				File selectedFile = fileChooser.getSelectedFile();
				
				FileIO.exportPlaylist(
						selectedFile.getAbsolutePath(), currentPlaylist);
			}
		}
	});
	//Edit mood button action
	editMoodButton.addActionListener(e -> {
		
		int selectedRow = songTable.getSelectedRow();
		
		if (selectedRow == -1) {
			JOptionPane.showMessageDialog(this, 
					"Please select a song first.");
			return;		
		}
		String title = songTable.getValueAt(selectedRow, 0).toString();
		String artist = songTable.getValueAt(selectedRow, 1).toString();
		
		String[] moodOptions = {
				"Happy", "Sad", "Energetic", 
				"Chill", "Romantic", "Dark"
		};
		
		String newMood = (String) JOptionPane.showInputDialog(this, 
				"Choose a new mood:",
				"Edit Mood",
				JOptionPane.PLAIN_MESSAGE,
				null,
				moodOptions,
				songTable.getValueAt(selectedRow, 3)
	);
		if (newMood != null) {
			for (Song song : library.getSongs()) {
				if (song.getTitle().equals(title)
						&& song.getArtist().equals(artist)) {
					
					song.setMood(newMood);
					
					FileIO.saveSongs("songs.txt", library);
					
					filterSongs();
					
					JOptionPane.showMessageDialog(this, 
							"Mood updated successfully!");
					return;
				}
			}
			JOptionPane.showMessageDialog(this,
					"Please select a song from My Library");
		}
	});
	//Rate Song button action
	rateSongButton.addActionListener(e -> {
		
		int selectedRow = songTable.getSelectedRow();
		
		if (selectedRow == -1) {
			JOptionPane.showMessageDialog(this,
				"Please select a song first.");
			return;
		}
		
		String title = songTable.getValueAt(selectedRow, 0).toString();
		String artist = songTable.getValueAt(selectedRow, 1).toString();
		
		Integer[] ratings = {0, 1, 2, 3, 4, 5};
		
		Integer newRating = (Integer) JOptionPane.showInputDialog(
				this,
				"Rate this song (0 = Unrated):",
				"Rate Song",
				JOptionPane.PLAIN_MESSAGE,
				null,
				ratings,
				songTable.getValueAt(selectedRow, 4)
	 );
		
	if (newRating != null) {
		
		for (Song song : library.getSongs()) {
			
			if (song.getTitle().equals(title)
					&& song.getArtist().equals(artist)) {
				
				song.setRating(newRating);
				
				FileIO.saveSongs("songs.txt", library);
				
				filterSongs();
				
				JOptionPane.showMessageDialog(this, 
						"Rating updated successfully!");
				
				return;
			}
		}
		JOptionPane.showMessageDialog(this, 
				"Please select a song from My Library.");
		}
	});
	//Edit Album button action
	editAlbumButton.addActionListener(e -> {
		
		int selectedRow = songTable.getSelectedRow();
		
		if (selectedRow == -1) {
			JOptionPane.showMessageDialog(this, 
					"Please select a song first.");
			return;
			
		}
		
		String title = songTable.getValueAt(selectedRow, 0).toString();
		String artist = songTable.getValueAt(selectedRow, 1).toString();
		
		String newAlbum = JOptionPane.showInputDialog(
				this,
				"Enter album name:",
				songTable.getValueAt(selectedRow, 5)	
	);
	
	if (newAlbum == null) {
		return;
	}
	if (newAlbum.trim().isEmpty()) {
		JOptionPane.showMessageDialog(this,
				"Please enter an album name.");
		return;
	}
	for (Song song : library.getSongs()) {
		
		if (song.getTitle().equals(title)
				&& song.getArtist().equals(artist)) {
			
			song.setAlbum(newAlbum.trim());
			
			FileIO.saveSongs("songs.txt", library);
			
			filterSongs();
			
			JOptionPane.showMessageDialog(this, 
					"Album updated successfully!");
			return;
		}
	}
	
	JOptionPane.showMessageDialog(this, 
			"Please select a song from My Library.");
	});
		setVisible(true);
	}
	
	private void suggestMood() {
		 
		if (!sectionLabel.getText().equals("My Library")) {
			JOptionPane.showMessageDialog(this, 
					"Please switch to My Library first.");
			return;
		}
		int selectedRow = songTable.getSelectedRow();
		
		if(selectedRow == -1) {
			JOptionPane.showMessageDialog(this, 
					"Please select a song first.");
			return;
		}
		
		int modelRow = songTable.convertRowIndexToModel(selectedRow);
		
		String title = tableModel.getValueAt(modelRow, 0).toString();
		String artist = tableModel.getValueAt(modelRow, 1).toString();
		
		for (Song song : library.getSongs()) {
			
			if (song.getTitle().equalsIgnoreCase(title) &&
					song.getArtist().equalsIgnoreCase(artist)) {
				
				String suggestedMood = MoodClassifier.classifyMood(song);
				
				if (suggestedMood.equals("Unlabeled")) {
					JOptionPane.showMessageDialog(this,
							"Unable to determine a mood for this song.");
					return;
				}
				
				int choice = JOptionPane.showConfirmDialog(this, 
						"Song: " + song.getTitle() +
						"\nCurrent Mood: " + song.getMood() +
						"\nSuggested Mood: " + suggestedMood +
						"\n\nWould you like to apply this mood?",
						"Mood Suggestion",
						JOptionPane.YES_NO_OPTION);
				
				if (choice == JOptionPane.YES_OPTION) {
					
					song.setMood(suggestedMood);
					
					FileIO.saveSongs("songs.txt", library);
					
					filterSongs();
				}
				return;
			}
		}
		JOptionPane.showMessageDialog(this, 
				"Please select a song from My Library.");
	}
	//Display songs in the table
	private void updateTable(ArrayList<Song> songs) {
		tableModel.setRowCount(0);
		
		for(Song song : songs) {
			Object[] row = {
					song.getTitle(),
					song.getArtist(),
					song.getGenre(),
					song.getMood(),
					song.getRating(),
					song.getAlbum()
			};
			tableModel.addRow(row);
		}
		songCountLabel.setText(songs.size() + " songs");
	}
	
	//Filter songs based on user selection
	private void filterSongs() {
		String mood = (String) moodBox.getSelectedItem();
		String genre = (String) genreBox.getSelectedItem();
		
		ArrayList<Song> results;
		
		if (mood.equals("All") && genre.equals("All")) {
			results = library.getSongs();
		} else if (mood.equals("All")) {
			results = library.filterByGenre(genre);
		} else if (genre.equals("All")) {
			results = library.filterByMood(mood);
		} else {
			results = library.filterByMoodAndGenre(mood, genre);
		}
		//Search by title or artist
		String search = searchField.getText().trim().toLowerCase();
		
		ArrayList<Song> searchResults = new ArrayList<>();
		
		for (Song song : results) {
			if (song.getTitle().toLowerCase().contains(search)
					|| song.getArtist().toLowerCase().contains(search)) {
				searchResults.add(song);
			}
				
		}
		updateTable(searchResults);
	}
	
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new MoodMixGui());

	}

}

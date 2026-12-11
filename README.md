MoodMix
Your music. Your mood.
CSCI 211 — Final Project Rhode Island College Fall 2026
Project Overview
MoodMix is a Java-based desktop application designed to personalize music discovery and simplify music library organization. The application allows users to search, filter, categorize, and organize songs based on their moods, genres, and personal preferences.
The inspiration behind MoodMix came from the difficulty of finding songs that match a specific mood within a large music library. Rather than manually searching through hundreds of songs, users can generate personalized playlists and discover new music through a centralized application.
MoodMix combines object-oriented programming, file handling, data collections, a graphical user interface, and a weighted mood classification algorithm to create an interactive music management experience.
Features
Music Library Management
	•	Import songs from CSV files.
	•	Search for songs by title or artist.
	•	Filter songs by mood and genre.
	•	Combine mood and genre filters.
	•	Prevent duplicate songs from being added.
	•	Edit song moods and album information.
	•	Assign personal song ratings.
	•	Sort songs using table columns.
	•	Save library modifications between sessions.
Music Discovery
	•	Discover songs from a separate recommendation library.
	•	Receive recommendations based on selected moods and genres.
	•	Explore music outside of the user’s existing library.
Playlist Management
	•	Automatically generate playlists from filtered songs.
	•	Manually select songs to create customized playlists.
	•	Shuffle playlists.
	•	Export playlists to text files.
Automatic Mood Classification
	•	Analyze song titles, artists, and album names.
	•	Automatically categorize imported songs without existing mood labels.
	•	Generate individual mood suggestions through the Suggest Mood button.
	•	Allow users to accept or reject suggested moods.
	•	Preserve existing user-assigned mood labels during imports.
	•	Leave unrecognized songs and tied classifications unlabeled.
Technologies Used
	•	Java
	•	Java Swing
	•	Eclipse IDE
	•	Git
	•	GitHub
  • Visual Studio Code 
  •	CSV and text file storage
Programming Concepts
MoodMix incorporates several fundamental and advanced introductory Java programming concepts:
	•	Object-oriented programming
	•	Encapsulation
	•	Constructors
	•	Getters and setters
	•	Input validation
	•	Conditional statements
	•	Boolean expressions
	•	Loops
	•	Arrays
	•	ArrayLists
	•	HashMaps
	•	Method overloading
	•	Exception handling
	•	File input and output
	•	String manipulation
	•	Event-driven programming
	•	Searching and filtering algorithms
	•	Graphical user interface development
Project Structure
Class
Description
Song.java
Represents individual songs and stores their metadata, mood, and rating.
SongLibrary.java
Manages song collections, searching, filtering, and duplicate prevention.
Playlist.java
Manages playlist creation, song selection, and shuffling.
RecommendationEngine.java
Generates music recommendations based on user preferences.
FileIO.java
Handles importing, saving, and exporting music data.
Validation.java
Provides input validation methods.
MoodClassifier.java
Implements the weighted mood classification algorithm.
MoodClassifierTest.java
Independently tests the mood classification algorithm.
MoodMixGui.java
Provides the graphical user interface and user interaction.
Main.java
Provides console-based testing of application functionality.
Mood Classification Algorithm
MoodMix uses a rule-based classification algorithm to estimate the mood of a song using its available metadata.
The algorithm initializes six mood categories in a HashMap:
	•	Happy
	•	Sad
	•	Energetic
	•	Chill
	•	Romantic
	•	Dark
Each category begins with a score of zero. The algorithm analyzes the song’s title, artist, and album and assigns weighted points based on predefined keywords and associations.
Classification Component
Weight
Song title
5 points
Album
3 points
Artist
2 points
The song title receives the highest weight because it may provide more specific information about an individual song. Artist associations receive the lowest weight because artists frequently produce music across multiple moods.
After calculating the scores, the algorithm compares all six categories and returns the mood with the highest score.
If no matching information is found or multiple moods share the highest score, the song remains Unlabeled.
Classification Example
Song: Heartless Artist: Kanye West Album: 808s & Heartbreak
Component
Mood
Score
Song title
No matching keyword
0
Artist
Energetic
2
Album
Sad
3
Suggested mood: Sad
The album association outweighs the artist association, resulting in a Sad classification.
This algorithm is based on predefined metadata rules rather than artificial intelligence, machine learning, or audio analysis. Users maintain control over their music library and can manually change any suggested classification.
Installation and Setup
Requirements
	•	Java Development Kit (JDK)
	•	Eclipse IDE or another compatible Java development environment
Running MoodMix
	1.	Clone or download the MoodMix GitHub repository.
	2.	Open Eclipse IDE.
	3.	Select File > Import.
	4.	Select General > Existing Projects into Workspace.
	5.	Locate the downloaded MoodMix project.
	6.	Import the project into Eclipse.
	7.	Expand the src folder and moodmix package.
	8.	Open MoodMixGui.java.
	9.	Select Run As > Java Application.
The application loads its sample music library and recommendation data from the included text files. These files should remain in the Java project’s working directory.
CSV File Format
MoodMix supports importing comma-separated values (CSV) files.
The expected column order is:
Title,Artist,Genre,Mood,Rating,Album
Example
Title,Artist,Genre,Mood,Rating,Album
Heartless,Kanye West,Hip-Hop,Sad,5,808s & Heartbreak
Stronger,Kanye West,Hip-Hop,Energetic,4,Graduation
Ocean Eyes,Billie Eilish,Pop,Sad,5,Dont Smile at Me
One Dance,Drake,Hip-Hop,,0,Views
Title, artist, and genre are the required fields. Mood, rating, and album information are optional.
Songs imported without mood labels are automatically analyzed by the mood classification algorithm. Existing mood labels are preserved.
Ratings range from zero to five, with zero representing an unrated song.
Fields containing commas should be enclosed in quotation marks.
How to Use MoodMix
Button
Function
My Library
Displays the user’s personal music collection.
Discover
Displays music recommendations.
Create Playlist
Creates an automatic or manually selected playlist.
Shuffle
Randomizes the current playlist.
Import
Imports songs from a CSV file.
Export
Saves a playlist to a text file.
Edit Mood
Changes the selected song’s mood.
Rate Song
Assigns a rating to the selected song.
Edit Album
Updates album information.
Suggest Mood
Generates a mood suggestion using the classification algorithm.
Users can also use the mood and genre dropdown menus, search bar, and sortable table columns to navigate their music library.
File Storage
File
Purpose
songs.txt
Stores the personal music library and saved modifications.
recommendations.txt
Stores the separate recommendation collection.
testMusic.csv
Provides sample data for testing CSV imports.
HeartbreakMix.txt
Provides an example of an exported playlist.
Testing and Validation
MoodMix was tested throughout development to evaluate individual components and their integration into the graphical user interface.
The mood classification algorithm was independently tested using MoodClassifierTest.java.
Test Song
Expected Classification
Heartless
Sad
I Miss You
Sad
Stronger
Energetic
Born to Die
Sad
Example
Unlabeled
Love and Tears
Unlabeled
Additional testing included CSV importing, duplicate prevention, combined filtering, playlist generation, song editing, data persistence, and automatic mood classification.
Input validation and exception handling were implemented to help prevent invalid user input and unexpected application errors.
Development Challenges
One of the primary challenges during development was designing a system that could organize music according to subjective emotional categories.
This challenge was addressed by implementing customizable mood labels and a weighted classification algorithm that allows users to accept, reject, or modify suggested moods.
Another challenge involved importing CSV files containing missing information and album names with commas. String processing, validation, and CSV parsing were implemented to improve compatibility with different file formats.
Developing the graphical user interface also required coordinating multiple components, action listeners, table updates, and persistent file storage.
GitHub was used throughout development to maintain version history and manage the addition of new features through branching.
Current Limitations
	•	Mood classification relies on predefined keywords and artist and album associations.
	•	Mood predictions may not accurately represent every song or listener’s interpretation.
	•	Each song currently supports one mood label.
	•	Recommendations are generated from a predefined collection rather than a live music streaming service.
	•	Music information is stored locally rather than in an external database.
	•	MoodMix organizes music metadata but does not stream or play audio.
Future Development
Potential improvements include:
	•	Integration with music streaming APIs.
	•	Support for multiple mood labels per song.
	•	Machine learning-based mood classification.
	•	Audio and lyrical analysis.
	•	More personalized recommendations based on listening history and ratings.
	•	Database integration.
	•	Expanded music discovery capabilities.
	•	Direct playlist synchronization with streaming platforms.
Conclusion
MoodMix demonstrates how Java programming concepts can be applied to a practical problem involving music organization and personalized discovery.
Through object-oriented design, data collections, file handling, graphical interface development, and algorithm implementation, MoodMix provides an interactive solution for organizing music according to individual preferences.
The project also demonstrates the importance of testing, validation, modular programming, and version control throughout the software development process.

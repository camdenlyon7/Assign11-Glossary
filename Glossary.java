package comprehensive;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.ArrayList;
import java.util.Collections;


/**
 * 
 */
public class Glossary {

	private TreeMap<String, List<DefinitionEntry>> dictionary;
	private int totalDefinitions;
	private HashMap<String, Integer> partCounts;
	
	public Glossary () {
		this.totalDefinitions = 0;
		this.dictionary = new TreeMap<>();
		this.partCounts = new HashMap<>();
		
	}
	/**
	 * Adds a new definition to the given word
	 * @param word, the word being define
	 * @param partOfSpeech, the part of speech of the word for the given definition
	 * @param definition, the definition to be added
	 */
	public void addDefinition(String word, String partOfSpeech, String definition) {
		List<DefinitionEntry> entries = dictionary.get(word); 
		if (entries == null) {
			entries = new ArrayList<>();
			dictionary.put(word, entries);
		}
		entries.add(new DefinitionEntry(partOfSpeech, definition));
		this.totalDefinitions ++;
		incrementPartOfSpeech(partOfSpeech);
	}
	
	/**
	 * prints the metaData of the Glossary
	 */
	public void printMetadata() {
		int size = this.dictionary.size();
		String average = "";
		String first = "";
		String last = "";
		if (size > 0) {
			first = this.dictionary.firstKey();
			last = this.dictionary.lastKey();
			average = String.format("%.3f", this.totalDefinitions/size);
		}
		System.out.println(size);
		System.out.println(this.totalDefinitions);
		System.out.println(average);
		System.out.println(this.partCounts.size());
		System.out.println(first);
		System.out.println(last);
	}
	
	/**
	 * prints all of the words in the glossary lexicographically between two words
	 * @param startWord, the word to start at
	 * @param endWord, the word to end at
	 */
	public void printWordsInRange(String startWord, String endWord) {
		if (startWord.compareTo(endWord) > 0) {
			System.out.println("Starting word cannot come alphabetically after ending word");
			return;
		}
		Map<String, List<DefinitionEntry>> rangeMap = dictionary.subMap(startWord, true, endWord, true);
		if (rangeMap.isEmpty()) {
			System.out.println("No words in range");
			return;
		}
		for (String word : rangeMap.keySet()) {
			System.out.println(word);
		}
	}

	/**
	 * print each part of speech and definition for the first word
	 */
	public void printFirstWordEntries() {
		String word = "";
		if (!this.dictionary.isEmpty())
			word = this.dictionary.firstKey();
		printEntriesForWord(word); 
	}
	
	/**
	 * print each part of speech and definition for the last word
	 */
	public void printLastWordEntries() {
		String word = "";
		if (!this.dictionary.isEmpty())
			word = this.dictionary.lastKey();
		printEntriesForWord(word); 
	}
	
	/**
	 * print each part of speech and definition for the given word
	 * @param word, the word to print the information of
	 */
	public void printWordEntries(String word) {
		printEntriesForWord(word); 
	}
	
	public List<DefinitionEntry> getEntries(String word){
		return null;
	}
	
	public void printPartsOfSpeechForWord(String word) {
		
	}
	
	public void saveToFile(String outputPath) throws IOException {
		try (java.io.BufferedWriter writer = 
			 new java.io.BufferedWriter(new java.io.Filewriter(outputPath))) {

			for (Map.Entry<String, List<DefinitionEntry>> wordEntry : dictionary.entrySet()) {
				String word = wordEntry.getKey();

				List<DefinitionEntry> entries = new ArrayList<>(wordEntry.getValue());
				Collections.sort(entries);

				for (DefinitionEntry entry : entries) {
					writer.write(word + ": :" + entry.getPartOfSpeech()
								 + ": :" + entry.getDefinition());
					writer.newLine();
				}
			}
	}
	
	/**
	 * Private helper to print each part of speech and definition for the given word
	 * @param word, the word to print the information about
	 */
	private void printEntriesForWord(String word) {
		List<DefinitionEntry> entries = dictionary.get(word);
		if (entries == null || entries.isEmpty()) {
			System.out.println("Word not found");
		}
		Collections.sort(entries);
		System.out.println(word);
		for (DefinitionEntry entry : entries) {
			System.out.println("\t" + entry.toString());
		}
	}
	
	/**
	 * private helper to increase the partOfSpeechCounts
	 * @param partOfSpeech
	 */
	private void incrementPartOfSpeech(String partOfSpeech) {
		if (this.partCounts.containsKey(partOfSpeech))
			this.partCounts.put(partOfSpeech, this.partCounts.get(partOfSpeech) + 1);
		else
			this.partCounts.put(partOfSpeech, 1);
	}
	
	/**
	 * private helper to decrease the partOfSpeechCounts
	 * @param partOfSpeech
	 */
	private void decrementPartOfSpeech(String partOfSpeech) {
		Integer count = this.partCounts.get(partOfSpeech);
		if (count == null)
			return;
		if (count <= 1)
			this.partCounts.remove(partOfSpeech);
		else
			this.partCounts.put(partOfSpeech, count - 1);
	}

}

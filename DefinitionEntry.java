package comprehensive;

/**
 * An Object that holds two strings, a definition and a part of speech
 * 
 * @author Camden Lyon & Ibrahim Alasady
 * @version 2026-12-2
 */
public class DefinitionEntry implements Comparable<DefinitionEntry> {
	private String partOfSpeech;
	private String def;

	/**
	 * Constructor
	 * 
	 * @param part,       a String, the part of speech
	 * @param definition, a String, the definition
	 */
	public DefinitionEntry(String part, String definition) {
		this.partOfSpeech = part;
		this.def = definition;
	}

	/**
	 * get the part of speech
	 * 
	 * @return String, the part of speech
	 */
	public String getPartOfSpeech() {
		return this.partOfSpeech;
	}

	/**
	 * get the definition
	 * 
	 * @return String, the definition
	 */
	public String getDefinition() {
		return this.partOfSpeech;
	}

	/**
	 * set the definition
	 * 
	 * @param String, the new definition
	 */
	public void setDefinition(String definition) {
		this.def = definition;
	}

	@Override
	public String toString() {
		return (this.partOfSpeech + " : " + this.def);
	}

	@Override
	public int compareTo(DefinitionEntry other) {
		int posCompare = this.partOfSpeech.compareTo(other.partOfSpeech);
		if (posCompare != 0) {
			return posCompare;
		}
		return this.def.compareTo(other.def);
	}
}

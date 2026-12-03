package comprehensive;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import java.util.List;

/**
 * Interacts with the user through command line to intake a glossary text file and create an operate a Glossary Object
 * 
 * @author Camden Lyon & Ibrahim Alasady
 * @version 2026-12-2
 */
public class Main {

	public static void main(String[] args) {
		if (args.length < 1) {
			System.out.println("Error: Missing file path.");
			return;
		}

		Glossary glossary = new Glossary();
		if (!loadGlossaryFromFile(args[0], glossary)) {
			return;
		}
		try (Scanner console = new Scanner(System.in)) {
			boolean running = true;
			while (running) {
				printMenu();
				String input = console.nextLine().trim();
				int choice;
				try {
					choice = Integer.parseInt(input);
				} catch (NumberFormatException e) {
					System.out.println("Invalid. Select a number from 1 to 11.\n");
					continue;
				}
				try {
					switch (choice) {
					case 1:
						glossary.printMetadata();
						break;
					case 2:
						handleWordsInRange(console, glossary);
						break;
					case 3:
						handleGetWord(console, glossary);
						break;
					case 4:
						glossary.printFirstWordEntries();
						break;
					case 5:
						glossary.printLastWordEntries();
						break;
					case 6:
						handleGetPartsOfSpeech(console, glossary);
						break;
					case 7:
						handleUpdateDefinition(console, glossary);
						break;
					case 8:
						handleDeleteDefinition(console, glossary);
						break;
					case 9:
						handleAddDefinition(console, glossary);
						break;
					case 10:
						handleSaveDictionary(console, glossary);
						break;
					case 11:
						running = false;
						break;
					default:
						System.out.println("Invalid option. Please select a number from 1 to 11");
					}
				} catch (Exception e) {
					System.out.println("An error occurred: " + e.getMessage());
				}
				System.out.println();
			}
		}
	}

	/**
	 * private helper method to make the glossary object from the file
	 * 
	 * @param filePath,
	 * @param glossary, the glossary object to fill
	 */
	private static boolean loadGlossaryFromFile(String filePath, Glossary glossary) {
		try (Scanner fileScanner = new Scanner(new File(filePath))) {
			while (fileScanner.hasNextLine()) {
				String line = fileScanner.nextLine();
				if (!line.isEmpty()) {
					String[] parts = line.split("::", 3);
					glossary.addDefinition(parts[0], parts[1], parts[2]);
				}
			}
			return true;
		} catch (FileNotFoundException e) {
			System.out.println("Error: Could not open file '" + filePath + "'.");
			return false;
		} catch (Exception e) {
			System.out.println("Error reading glossary file: " + e.getMessage());
			return false;
		}
	}

	/**
	 * private helper for printing the menu
	 */
	private static void printMenu() {
		System.out.println("Main menu");
		System.out.println("1.  Get metadata");
		System.out.println("2.  Get words in range");
		System.out.println("3.  Get word");
		System.out.println("4.  Get first word");
		System.out.println("5.  Get last word");
		System.out.println("6.  Get parts of speech");
		System.out.println("7.  Update definition");
		System.out.println("8.  Delete definition");
		System.out.println("9.  Add new definition");
		System.out.println("10.  Save dictionary");
		System.out.println("11.  Quit");
		System.out.println();
		System.out.print("Select an option: ");
	}

	/**
	 * private helper method to handle getting the parts of speech for a word
	 * 
	 * @param console
	 * @param glossary
	 */
	private static void handleGetPartsOfSpeech(Scanner console, Glossary glossary) {
		System.out.print("Select a word: ");
		String word = console.nextLine().trim();
		glossary.printPartsOfSpeechForWord(word);
	}

	/**
	 * private helper method to handle getting a word
	 * 
	 * @param console
	 * @param glossary
	 */
	private static void handleGetWord(Scanner console, Glossary glossary) {
		System.out.print("Select a word: ");
		String word = console.nextLine().trim();
		glossary.printWordEntries(word);
	}

	/**
	 * private helper method to handle getting a word
	 * 
	 * @param console
	 * @param glossary
	 */
	private static void handleWordsInRange(Scanner console, Glossary glossary) {
		System.out.print("Starting word: ");
		String startWord = console.nextLine().trim();
		System.out.print("Ending word: ");
		String endWord = console.nextLine().trim();
		glossary.printWordsInRange(startWord, endWord);
	}

	/**
	 * private helper for saveDictionary
	 * 
	 * @param console  Scanner used to read input
	 * @param glossary the glossary to save
	 */
	private static void handleSaveDictionary(Scanner console, Glossary glossary) {
		System.out.print("Enter file name: ");
		String outputPath = console.nextLine().trim();

		try {
			glossary.saveToFile(outputPath);
			System.out.println("Dictionary saved successfully.");
		} catch (IOException e) {
			System.out.println("Error saving dictionary: " + e.getMessage());
		}
	}

	/**
	 * private handler for addDef
	 * 
	 * @param console  Scanner used to read input
	 * @param glossary the glossary to save
	 */
	private static void handleAddDefinition(Scanner console, Glossary glossary) {
		System.out.print("Enter word: ");
		String word = console.nextLine().trim();

		System.out.print("Enter part of speech: ");
		String partOfSpeech = console.nextLine().trim();

		System.out.print("Enter definition: ");
		String definition = console.nextLine().trim();

		if (word.isEmpty() || partOfSpeech.isEmpty() || definition.isEmpty()) {
			System.out.println("Word, part of speech, and definition cannot be empty.");
			return;
		}

		glossary.addDefinition(word, partOfSpeech, definition);
		System.out.println("Definition added successfully.");
	}

	/**
	 * Private handler for deleteDef
	 * 
	 * @param console  Scanner used to read input
	 * @param glossary the glossary to save
	 */
	private static void handleDeleteDefinition(Scanner console, Glossary glossary) {
		System.out.print("Select a word: ");
		String word = console.nextLine().trim();

		List<DefinitionEntry> entries = glossary.getEntries(word);

		if (entries == null || entries.isEmpty()) {
			System.out.println("Word not found.");
			return;
		}

		for (int i = 0; i < entries.size(); i++) {
			System.out.println((i + 1) + ". " + entries.get(i));
		}

		System.out.print("Select a definition to delete: ");

		try {
			int choice = Integer.parseInt(console.nextLine().trim());

			if (choice < 1 || choice > entries.size()) {
				System.out.println("Invalid selection.");
				return;
			}

			glossary.deleteDefinition(word, choice - 1);
			System.out.println("Definition deleted successfully.");

		} catch (NumberFormatException e) {
			System.out.println("Invalid selection.");

		}
	}

	/**
	 * Private handler for UpdateDef
	 * 
	 * @param console  Scanner used to read input
	 * @param glossary the glossary to save
	 */
	private static void handleUpdateDefinition(Scanner console, Glossary glossary) {
		System.out.print("Select a word: ");
		String word = console.nextLine().trim();

		List<DefinitionEntry> entries = glossary.getEntries(word);

		if (entries == null || entries.isEmpty()) {
			System.out.println("Word not found.");
			return;
		}

		for (int i = 0; i < entries.size(); i++) {
			System.out.println((i + 1) + ". " + entries.get(i));
		}

		System.out.print("Select a definition to update: ");

		try {
			int choice = Integer.parseInt(console.nextLine().trim());

			if (choice < 1 || choice > entries.size()) {
				System.out.println("Invalid selection.");
				return;
			}

			System.out.print("Enter new definition: ");
			String newDefinition = console.nextLine().trim();

			if (word.isEmpty() || newDefinition.isEmpty()) {
			    System.out.println("Word and definition cannot be empty.");
			    return;
			}
			glossary.updateDefinition(word, choice - 1, newDefinition);

			System.out.println("Definition updated successfully.");

		} catch (NumberFormatException e) {
			System.out.println("Invalid selection.");
		}
	}

}

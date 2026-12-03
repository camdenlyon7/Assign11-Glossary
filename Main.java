package comprehensive;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.List;

/**
 * 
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
	            String input = console.nextLine().trim(); // what does .trim do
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
	
	private static void handleSaveDictionary(Scanner console, Glossary glossary) {
		// TODO Auto-generated method stub
		
	}

	private static void handleAddDefinition(Scanner console, Glossary glossary) {
		// TODO Auto-generated method stub
		
	}

	private static void handleDeleteDefinition(Scanner console, Glossary glossary) {
		// TODO Auto-generated method stub
		
	}

	private static void handleUpdateDefinition(Scanner console, Glossary glossary) {
		// TODO Auto-generated method stub
		
	}

	private static void handleGetPartsOfSpeech(Scanner console, Glossary glossary) {
		// TODO Auto-generated method stub
		
	}

	/**
	 * private helper method to handle getting a word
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
  *
  *@param console Scanner used to read input
  *@param glossary the glossary to save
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
  *
  *@param console Scanner used to read input
  *@param glossary the glossary to save
  */

	private static void handleAddDefinition(Scanner console, Glossary glossary) {
		System.out.print("Enter word: ");
		String word = console.nextLine().trim();

		System.out.print("Enter part of speech: ");
		String partOfSpeech = console.nextLine().trim();

		System.out.print("Enter definition: ");
		String definition = console.nextLine().trim();

		String[] validParts = {
			"noun", "verb", "adj", "adv",
			"pron", "prep", "conj", "interj"
		};

		boolean valid = false;

		for (String part : validParts) {
			if (part.equals(partofSpeech)) {
				valid = true;
				break;
			}
		}

		if (!valid) {
			System.out.println("Invalid part of speech.");
			return;
		}

		glossary.addDefinition(word, partOfSpeech, definition);
		System.out.println("Definition added successfully.");
	}
/**
  *
  *@param console Scanner used to read input
  *@param glossary the glossary to save
  */

	private static void handledeleteDefinition(Scanner console, Glossary glossary) {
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

			glossary.deleteDefinition(word, entries.get(choice - 1));
			System.out.println("Definition deleted successfully.");

		} catch (NumberFormatException e) {
			System.out.println("Invalid selection.");

		}
/**
  *
  *@param console Scanner used to read input
  *@param glossary the glossary to save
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
				int choice = Integer.parseInt(console.nextLIne().Trim());

				if (choice < 1 || choice > entries.size()) {
					System.out.print("Invalid selection.");
					return;
				}

				System.out.print("Enter new definition: ");
				String newDefinition = console.nextLine().trim();

				glosary.updateDefinition(word, entries.get(choice - 1), newDefinition);

				System.out.println("Definition updated successfully.");

			} catch (NumberFormatException e) {
				System.out.println("Invalid selection.");
			}
		}
		
	
	
	
}

package fr.utbm.ap4b.model;

import java.io.File;                  // Import the File class
import java.io.FileNotFoundException; // Import this class to handle errors
import java.util.Objects;
import java.util.Scanner;             // Import the Scanner class to read text files


public class ReadBoards {

	static private File myObj = new File("src/main/java/fr/utbm/ap4b/model/boards.txt");

	static public String[] getSpecializations() {

		String[] Specializations = new String[39];

		// try-with-resources: Scanner will be closed automatically
		try (Scanner myReader = new Scanner(myObj)) {

			int index = 0;

			boolean boolSpecializations = false;

			while (myReader.hasNextLine()) {

				String data = myReader.nextLine();

				if (Objects.equals(data, "Début Villes")) {
					boolSpecializations = true;
    				continue;
				}

				if (Objects.equals(data, "Fin Villes")) {
					myReader.close();
					break;
				}

				if (boolSpecializations) {
					Specializations[index] = data;
					// System.out.println(data);
					index++;
				}

			}

		} catch (FileNotFoundException e) {
			System.out.println("An error occurred.");
			e.printStackTrace();
		}

		return Specializations;
	}

	// // Pour tester
	// public static void main(String[] args) {
		
	// 	ReadBoards test = new ReadBoards();

	// 	test.getSpecializations();

	// }
}


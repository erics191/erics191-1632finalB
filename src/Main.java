import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Set;

public class Main {
     static void main(){
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter input filename: ");
        String fileName = keyboard.nextLine();

        try {
            Scanner inputFile = new Scanner(new File(fileName));
            int caseNumber = 1;

            while (inputFile.hasNextLine()) {
                String line = inputFile.nextLine().trim();

                if (line.equals("=")) {break;}

                if (line.isEmpty()) {continue;}

                String digits = line.substring(0, line.indexOf('='));

                ExpressionSolver solver = new ExpressionSolver(digits);
                Set<String> solutions = solver.solve();

                System.out.println("Problem " + caseNumber);

                if (solutions.isEmpty()) {
                    System.out.println("  IMPOSSIBLE");

                } else {
                    for (String solution : solutions) {
                        System.out.println("  " + solution);
                    }
                }
                caseNumber++;
            }

            inputFile.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }

        keyboard.close();
    }
}


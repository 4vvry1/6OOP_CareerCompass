/*
    Group 5 Members:
    Basilio, Rainier P.
    Lumba, Sam Lloyd E.
    Mendoza, Clarence V.
    Palma, Juan Carlos M.

    SECTION: CYB - 201

 */

import java.util.ArrayList;
import java.util.Map;
import java.util.Scanner;

public class Main {
    static Scanner in = new Scanner(System.in);
    
    public static void main(String[] args) {
        CSVparser csvParser = new CSVparser("fields_database.csv"); 
        Map<String, int[]> database = csvParser.parse();

        String[] traits = {
            "\u001B[33m" + "Analytical Thinking" + "\u001B[0m", //0
            "\u001B[33m" + "Creativity" + "\u001B[0m", //1
            "\u001B[33m" + "Communication" + "\u001B[0m", //2
            "\u001B[33m" + "Leadership" + "\u001B[0m", //3
            "\u001B[33m" + "Computer Literacy" + "\u001B[0m", //4
            "\u001B[33m" + "Logical Structuring" + "\u001B[0m", //5
            "\u001B[33m" + "Adaptability" + "\u001B[0m", //6
            "\u001B[33m" + "Work Indepedence" + "\u001B[0m", //7
            "\u001B[33m" + "Curiosity" + "\u001B[0m", //8
            "\u001B[33m" + "Strategic Vision" + "\u001B[0m" //9
        };

        String [] desc = {
            "Ability to evaluate information logically.", //0
            "Generating original ideas or solutions.", //1
            "Ability to communicate effectively with others.", //2
            "Guiding, motivating, and influencing others.", //3
            "Proficiency in digital tools. ", //4
            "Breaking down problems into logical steps.", //5
            "Openness to change and learning new methods.", //6
            "Ability to work withour constant supervision.", //7
            "Drive to explore and expand knowledge.", //8
            "Seeing the bigger picture and long-term goals."  //9 
        };

        Exception_Messages errorMsg = new Exception_Messages();

        ArrayList<Candidate> candidates = new ArrayList<>(); // ArrayList to store candidates

        boolean cont = true;
        
        System.out.println("\u001B[1m\u001B[33m\n╔════════════════════════╗"); 
        System.out.println("║ === CAREER COMPASS === ║");   //Program header
        System.out.println("╚════════════════════════╝\u001B[0m");
        while (cont) {
            System.out.println("\u001B[32m=======================================================\n\u001B[0m");
            System.out.print("Enter your name: ");
            String name = in.nextLine();

            int age = 0;
            boolean validAge = false;
            while (!validAge) {
                try {
                    System.out.print("Enter your age: ");
                    String temp = in.nextLine();

                    if (temp.trim().isEmpty()) {
                        throw new Program_Exception(errorMsg.messages[3]);
                    }
                    age = Integer.parseInt(temp);
                    if (age < 1) {
                        throw new Program_Exception(errorMsg.messages[1]);
                    }
                    validAge = true;
                } catch (Program_Exception e) {
                    System.out.println(e.getMessage());
                } catch (NumberFormatException e){
                    System.out.println(errorMsg.messages[7]);
                } catch (Exception e) {
                    System.out.println(errorMsg.messages[6]);
                }
            }
                
    
            char gender = ' ';
            boolean validGender = false;
            String validOptions = "MFO";

            while (!validGender) {
                try {
                    System.out.print("Enter your gender (M/F/O): ");
                    String genderInput = in.nextLine().trim().toUpperCase();
                    
                    if (genderInput.isEmpty()) {
                        throw new Program_Exception(errorMsg.messages[3]);
                    }
                    
                    if (genderInput.length() != 1) {
                        throw new Program_Exception(errorMsg.messages[9]);
                    }
                    
                    char ch = genderInput.charAt(0);
                    if (validOptions.indexOf(ch) == -1) {
                        throw new Program_Exception("\u001B[31m" + "Error: Invalid input '" + ch + "'. Please enter M, F, or O."  + "\u001B[0m"); 
                    }
                    
                    gender = ch;
                    validGender = true;
                    
                } catch (Program_Exception e) {
                    System.out.println(e.getMessage());
                } catch (Exception e) {
                    System.out.println(errorMsg.messages[6]);
                }
            }

            System.out.println();
            System.out.println("\u001B[34m" + "=============== Rate Your Traits (0-10) ===============" + "\u001B[0m");
            
            Traits[] traitsArr = new Traits[traits.length];

            //Ask the user for their score on each trait
            for(int i = 0; i < traits.length; i++) {
                int score;
                boolean valid = false;
                

                while(!valid) {
                    try{
                    System.out.print(traits[i] + ": " + desc[i] + "\n" + "Score: ");
                    String temp = in.nextLine();
                    System.out.println();
                        if(temp.trim().isEmpty()){
                            throw new Program_Exception(errorMsg.messages[3]);
                        }
                        
                        score = Integer.parseInt(temp);
                        
                        if (score < 0 || score > 10) {
                            throw new Program_Exception(errorMsg.messages[0]);
                        }
                        else {
                            traitsArr[i] = new Traits(traits[i], desc[i], score); // create Trait object and store in array
                            valid = true;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println(errorMsg.messages[7]);
                    } catch (Program_Exception p) {
                        System.out.println(p.getMessage()); 
                    }
                }
              
            }            
            Candidate candidate = new Candidate(name, age, gender, traitsArr); // create candidate object
            candidates.add(candidate);
            
            char repeat;
            boolean validChoice = false;
            String validRepeatChoice = "YN";
            
            //loop if the user wants to continue to input another user
            while (!validChoice) {
                try {
                    System.out.print("Would you like to continue? [Y/N]: ");
                    String repeatInput = in.nextLine().trim().toUpperCase();
                    
                    if (repeatInput.isEmpty()) {
                        throw new Program_Exception(errorMsg.messages[3]);
                    }
                    
                    if (repeatInput.length() != 1) {
                        throw new Program_Exception(errorMsg.messages[9]);
                    }
                    
                    char ch = repeatInput.charAt(0);
                    if (validRepeatChoice.indexOf(ch) == -1) {
                        throw new Program_Exception(errorMsg.messages[4]);
                    }
                    
                    repeat = ch;
                    validChoice = true;

                    if (repeat == 'N') {
                        cont = false;
                        break;
                    }
                    
                } catch (Program_Exception e) {
                    System.out.println(e.getMessage());
                } catch (Exception e) {
                    System.out.println(errorMsg.messages[6]);
                }
            }
        }
        
        System.out.println();
        System.out.println("\u001B[33m" + "*************** ALL CANDIDATES ENTERED ***************" + "\u001B[0m");
        System.out.println("\u001B[36m" + "               CAREER ASSESSMENT RESULTS                 " + "\u001B[0m");
        System.out.println("\u001B[33m" + "=======================================================" + "\u001B[0m");
        System.out.println("Number of Candidates Evaluated: " + candidates.size() + "\n");
        
        //Print each candidate info, traits scores, and best career match
        for (int i = 0; i < candidates.size(); i++) {
            candidates.get(i).display();
            Scorer sc = new Scorer(candidates.get(i).getScores(), database);
            sc.correlateScores();
            sc.displayHighest();
        }
        
        System.out.println();
        System.out.println("\u001B[32m=======================================================\n\u001B[0m");
    }
}
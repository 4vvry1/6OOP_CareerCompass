/*
    Group 5 Members:
    Basilio, Rainier P.
    Lumba, Sam Lloyd E.
    Mendoza, Clarence V.
    Palma, Juan Carlos M.

    SECTION: CYB - 201

 */

import java.util.LinkedHashMap;
import java.util.Map;

public class Scorer {
    private int[] inputScores;
    private Map<String, int[]> database;
    Map<String, Integer> weightedScores = new LinkedHashMap<>();

    // constructor
    public Scorer(int[] inputScores, Map<String, int[]> database) {
        this.inputScores = inputScores;
        this.database = database;
    }
    // method to calculate weighted scores from user input and database field requirements
    public void correlateScores() {
        int totalWeighted = 0;
        
        for (Map.Entry<String, int[]> en : database.entrySet()) {
            String key = en.getKey();
            int[] arr = en.getValue();
            
            for (int i = 0; i < arr.length; i++) {
                totalWeighted += arr[i] * inputScores[i]; // multiply input score for each trait and field trait requirements    
            }
            weightedScores.put(key, totalWeighted);
            totalWeighted = 0; // reset counter
        }
    }

    public void displayHighest() {
        String bestKey = null;
        int bestValue = 0;

        // iterate through dictionary
        for (Map.Entry<String, Integer> en : weightedScores.entrySet()) {
            if (en.getValue() > bestValue) {
                bestValue = en.getValue();
                bestKey = en.getKey();
            }
        }
        System.out.println("\u001B[33m" + "*** Best career match data: " + bestKey + " ***\u001B[0m");
    }
}
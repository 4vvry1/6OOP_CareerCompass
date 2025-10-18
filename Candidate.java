/*
    Group 5 Members:
    Basilio, Rainier P.
    Lumba, Sam Lloyd E.
    Mendoza, Clarence V.
    Palma, Juan Carlos M.

    SECTION: CYB - 201

 */

public class Candidate {
    private String name;
    private int age;
    private char gender;
    private Traits[] traits = new Traits[10]; // array of objects to store 10 traits

    public Candidate(String name, int age, char gender, Traits[] traits) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.traits = traits;
    }
    public void display() {
        System.out.println("\n\u001B[32m=======================================================\u001B[0m");
        System.out.println("\u001B[33m" + "CANDIDATE PROFILE" + "\u001B[0m");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("\u001B[32m" + "------------------------------------------" + "\u001B[0m");
        System.out.println("\u001B[33m" + "             TRAITS ASSESSMENT" + "\u001B[0m");
        System.out.println("\u001B[32m" + "------------------------------------------" + "\u001B[0m");

        for (int i = 0; i < traits.length; i++) {
            System.out.println((i + 1) + ". " + traits[i].getName() + " - Score: " + traits[i].getScore() + "/10");
            System.out.println("   " + traits[i].getDescription());
            System.out.println("");
        }
        System.out.println("\u001B[32m=======================================================\n\u001B[0m");
    }

    public int[] getScores(){
        int[] scores = new int[traits.length]; // create array to hold scores
        for (int i = 0; i < traits.length; i++) {
            scores[i] = traits[i].getScore(); // get score from each Traits object
        }
        return scores; // return all scores as an array
    }
}
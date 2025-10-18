/*
    Group 5 Members:
    Basilio, Rainier P.
    Lumba, Sam Lloyd E.
    Mendoza, Clarence V.
    Palma, Juan Carlos M.

    SECTION: CYB - 201

 */

public class Traits {
    private String name;
    private String description;
    private int score;

    //Initialize name, description, and score for each trait
    public Traits(String name, String desc, int score){
        this.name = name;
        this.score = score;
        description = desc;
    }

    //Display traits and its description with score
    public void display(){
        System.out.println(name + ": " + description);
        System.out.println("Score: " + score);
    }
    
    // getters 
    public String getName(){
        return name;
    }
    public String getDescription(){
        return description;
    }
    public int getScore(){
        return score;
    }
}
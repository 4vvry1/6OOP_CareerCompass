/*
    Group 5 Members:
    Basilio, Rainier P.
    Lumba, Sam Lloyd E.
    Mendoza, Clarence V.
    Palma, Juan Carlos M.

    SECTION: CYB - 201

 */

import java.util.Map;
public abstract class AbstractParser {
    protected String file_path;

    // constructor
    public AbstractParser(String file_path){
        this.file_path = file_path;
    }
    // abstract method
    abstract public Map<String, int[]> parse();
}

/*
    Group 5 Members:
    Basilio, Rainier P.
    Lumba, Sam Lloyd E.
    Mendoza, Clarence V.
    Palma, Juan Carlos M.

    SECTION: CYB - 201

 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

public class CSVparser extends AbstractParser{
    // constructor
    public CSVparser(String file_path){
        super(file_path);
    }
    // implemented parse() method
    @Override
    public Map<String, int[]> parse(){
        String line;
        Map<String, int[]> field_values = new LinkedHashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(file_path))) {
            while ((line = reader.readLine()) != null) {
                
                String[] values = line.split(","); // split by comma
                String key = values[0].replace("\uFEFF","").trim(); // store the first column as key

                // create array for field requirement values
                int[] requirements = new int[values.length - 1];
                for (int i = 1; i < values.length; i++) {
                    requirements[i - 1] = Integer.parseInt(values[i]);
                }
                // store key and value to map
                field_values.put(key, requirements); 
            }
            
        } catch (IOException e) {
            System.out.println("An error occurred. " + e.getMessage());

        }
        return field_values;
    }
}

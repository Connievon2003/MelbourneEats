import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class Restaurants2 {
	private ArrayList<ArrayList<String>> restaurantL;
	private ArrayList<String> restNamesList;
	private HashMap<String,String> restCategoriesMap;
	

	public Restaurants2() throws IOException{
		this.restaurantL = new ArrayList<>();
		this.restCategoriesMap = new HashMap<>();
		this.restNamesList = new ArrayList<>();
		restaurantList();
		categoriesMap(this.restaurantL);
		restNames(this.restaurantL);
	}
	
	// Processes the input from a document containing the details of each restaurants an 
	// it's menus. It stores each restaurant details in an ArrayList ant then stores it into
	// a double ArrayList.
    private ArrayList<ArrayList<String>> restaurantList() throws IOException {
		
		List<String> txtArray = new ArrayList<>();
        try {
        	// load the data from file into an array list.
        	txtArray = Files.readAllLines(Paths.get("Restaurants.txt"));

        } catch (FileNotFoundException e) {
            System.out.println("The file could not be found");
            e.printStackTrace();
        }

		for(int i=0; i < txtArray.size(); i++){
			
			String restIndividual = txtArray.get(i);
			String [] restIndividualSplit = restIndividual.split(",");
			ArrayList<String> temp = new ArrayList<>(Arrays.asList(restIndividualSplit));
			temp.remove(2);
			restaurantL.add(temp);
		
		}
		return restaurantL;
		
	}
	
	// Stores the classification from each restaurant into a hashmap to be accessed later by 
	// Driver Class to search by restaurant category.
	private HashMap<String, String> categoriesMap(ArrayList<ArrayList<String>> restaurantL2) {
			int i;
			int j; 
			for (i = 0; i < restaurantL2.size(); i++){
				for (j = 0; j < restaurantL2.get(i).size(); j++){
					String key = restaurantL2.get(i).get(0);
					String value = restaurantL2.get(i).get(1).replaceAll("\\s+", "");
					restCategoriesMap.put(key, value);
				}
			}
			return restCategoriesMap;
	}

	// Stores the names of each restaurant to be used to search by restaurant name.
	private ArrayList<String> restNames(ArrayList<ArrayList<String>> restaurantL2){
		int i; 
		for (i = 0; i < restaurantL2.size(); i++){
				String names = restaurantL2.get(i).get(0);
				restNamesList.add(names);
		}
		return restNamesList;
	}
	
	public List<ArrayList<String>> getRestaurantL(){
		return this.restaurantL;
	}
	public Map<String, String> getRestCategoriesMap(){
		return this.restCategoriesMap;
	}
	public List<String> getRestNames(){
		return this.restNamesList;
	}
	
}


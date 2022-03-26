
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class Restaurants {
	private ArrayList<ArrayList<String>> restaurantL;
	private HashMap<String,String> restCategoriesMap;

	public Restaurants() throws IOException{
		this.restaurantL = new ArrayList<>();
		this.restCategoriesMap = new HashMap<>();
		restaurantList();
		categoriesMap(this.restaurantL);
	}
	
    ArrayList<ArrayList<String>> restaurantList() throws IOException {
		
		List<String> txtArrayL = new ArrayList<>();
        try {
        	// load the data from file into an array list.
        	txtArrayL = Files.readAllLines(Paths.get("Restaurants.txt"));

        } catch (FileNotFoundException e) {
            System.out.println("The file could not be found");
            e.printStackTrace();
        }

		for(int i=0; i < txtArrayL.size(); i++){
			
			String restIndividual = txtArrayL.get(i);
			String [] restIndividualSplit = restIndividual.split(",");
			ArrayList<String> temp = new ArrayList<>(Arrays.asList(restIndividualSplit));
			temp.remove(2);
			restaurantL.add(temp);
		
		}
		return restaurantL;
		
	}

	HashMap<String, String> categoriesMap(ArrayList<ArrayList<String>> restaurantL2) {
			int i, j; 
			for (i = 0; i < restaurantL2.size(); i++){
				for (j = 0; j < restaurantL2.get(i).size(); j++){
					String key = restaurantL2.get(i).get(0);
					String value = restaurantL2.get(i).get(1);
					restCategoriesMap.put(key, value);
				}
			}
			return restCategoriesMap;
	}

	public List<ArrayList<String>> getRestaurantL(){
		return this.restaurantL;
	}
	
	public Map<String, String> getRestCategoriesMap(){
		return this.restCategoriesMap;
	}
	
    /*public static void main(String[] args) throws IOException{
		Restaurants r = new Restaurants();
		//System.out.println();
    	//System.out.println(r.restaurantList());
		//System.out.println();
		//System.out.println(r.getRestaurantL());
		//System.out.println();
		//System.out.println(r.categoriesMap(r.restaurantL));
		//System.out.println();
		//System.out.println(r.getRestCategoriesMap());
		  
    }*/
}


import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class Restaurants2 {
	private ArrayList<ArrayList<String>> restaurantL;
	private HashMap<String,String> restCategoriesMap;
	private ArrayList<String> restNamesList;

	public Restaurants2() throws IOException{
		this.restaurantL = new ArrayList<>();
		this.restCategoriesMap = new HashMap<>();
		this.restNamesList = new ArrayList<>();
		restaurantList();
		categoriesMap(this.restaurantL);
		restNames(this.restaurantL);
	}
	
    private ArrayList<ArrayList<String>> restaurantList() throws IOException {
		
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
			/*String [] newArrayNoSpaces = new String[restIndividualSplit.length];
			for(int j = 0; j < newArrayNoSpaces.length; j++){
				newArrayNoSpaces[j] = restIndividualSplit[j].replaceAll("\\s+", "");
			}*/
			ArrayList<String> temp = new ArrayList<>(Arrays.asList(restIndividualSplit));
			temp.remove(2);
			//Funciona pero las palabras todas quedan pegadas
			ArrayList<String> tempNoSpaces = new ArrayList<>();
			for(int j = 0; j < temp.size(); j++){
				String tempNew = temp.get(j).replaceAll("\\s+", "");
				tempNoSpaces.add(tempNew);
			}
			restaurantL.add(tempNoSpaces);
		
		}
		return restaurantL;
		
	}

	private HashMap<String, String> categoriesMap(ArrayList<ArrayList<String>> restaurantL2) {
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
	
    public static void main(String[] args) throws IOException{
		Restaurants2 r = new Restaurants2();
		//System.out.println();
    	//System.out.println(r.restaurantList());
		//System.out.println();
		//System.out.println(r.getRestaurantL());
		//System.out.println();
		System.out.println(r.categoriesMap(r.restaurantL));
		//System.out.println();
		//System.out.println(r.getRestCategoriesMap());
		//System.out.println(r.getRestNames());
    }
}


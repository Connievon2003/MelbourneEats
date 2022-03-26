import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class Restaurants2 {
	private ArrayList<ArrayList<String>> restaurantL;
	private ArrayList<String> restNamesList;
	private HashMap<String,String> restCategoriesMap;
	private HashMap<String,Double> menuPricesMap;

	public Restaurants2() throws IOException{
		this.restaurantL = new ArrayList<>();
		this.restCategoriesMap = new HashMap<>();
		this.restNamesList = new ArrayList<>();
		this.menuPricesMap = new HashMap<>();
		restaurantList();
		categoriesMap(this.restaurantL);
		restNames(this.restaurantL);
		productsMap(restaurantL);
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
			ArrayList<String> temp = new ArrayList<>(Arrays.asList(restIndividualSplit));
			temp.remove(2);
			restaurantL.add(temp);
		
		}
		return restaurantL;
		
	}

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

	private ArrayList<String> restNames(ArrayList<ArrayList<String>> restaurantL2){
		int i; 
		for (i = 0; i < restaurantL2.size(); i++){
				String names = restaurantL2.get(i).get(0);
				restNamesList.add(names);
		}
		return restNamesList;
	}

	private HashMap<String, Double> productsMap(ArrayList<ArrayList<String>> restaurantL2){
		ArrayList<String> selectedRestaurant = new ArrayList<>();
		String namePrice = this.restNamePrice;
		//String namePrice ="Kedai Satay";
        for (int i = 0; i < restaurantL2.size(); i++){
            if (restaurantL2.get(i).get(0).matches(namePrice)){
                selectedRestaurant.addAll(restaurantL2.get(i));
            }
        }

		List<String> productList = new ArrayList<>();
        for (int i = 2; i < selectedRestaurant.size(); i++){
            String menu = selectedRestaurant.get(i).replaceAll("[-$].*","");
            Double prices = Double.parseDouble(selectedRestaurant.get(i).replaceAll("^.*[-$]",""));
            menuPricesMap.put(menu,prices);
            productList.add(menu);
        }
		return menuPricesMap;
	}
	
	public List<ArrayList<String>> getRestaurantL(){
		return this.restaurantL;
	}

	public Map<String, String> getRestCategoriesMap(){
		return this.restCategoriesMap;
	}

	public Map<String, Double> getMenuPricesMap(){
		return this.menuPricesMap;
	}

	public List<String> getRestNames(){
		return this.restNamesList;
	}

	/**
	 * public static void main(String[] args) throws IOException{
		Restaurants2 r = new Restaurants2();
		System.out.println(r.productsMap(r.restaurantL));
	}
	 */
	
}


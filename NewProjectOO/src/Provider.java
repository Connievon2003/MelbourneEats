import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Provider {
    private ArrayList<ArrayList<String>> restaurantL;

    private Provider(ArrayList<ArrayList<String>> restaurantL) throws IOException{
        this.restaurantL = new ArrayList<>();
        restaurantList();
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

    public List<ArrayList<String>> getRestaurantL(){
		return this.restaurantL;
	}
}

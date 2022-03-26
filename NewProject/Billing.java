import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Billing {
    private double price;
    private int amount;
    private String selectedRestName;
    
    public Billing(String selectedRestName){
        this.price = price;
        this.amount = amount;
        this.selectedRestName = selectedRestName;
    }

    public static void menus() throws IOException {
        Restaurants2 r = new Restaurants2();
        java.util.List<ArrayList<String>> restList = List.copyOf(r.getRestaurantL());
        ArrayList<String> selectedRestaurant = new ArrayList<>();
            for (int i = 0; i < restList.size(); i++){
                if (restList.get(i).get(0).matches(selectedRestName)){
                    selectedRestaurant.addAll(restList.get(i));
                }
            }
        List<String> productList = new ArrayList<>();

        HashMap<String,Double> menuPricesMap = new HashMap<>();
        for (int i = 2; i < selectedRestaurant.size(); i++){
            String menu = selectedRestaurant.get(i).replaceAll("[-$].*","");
            String prices = selectedRestaurant.get(i).replaceAll("^.*[-$]","");
            menuPricesMap.put(menu, Double.parseDouble(prices));
            productList.add(menu);
        }
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public int getAmount() {
        return amount;
    }
    public void setAmount(int amount) {
        this.amount = amount;
    }
    public String getRestNamePrice(){
		return this.restNamePrice;
	}
    public void setRestNamePrice(String restNamePrice) {
        this.restNamePrice = restNamePrice;
    }

}

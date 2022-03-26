import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Billing {
    
    private static String selectedRestaurant;
    private static Scanner sc = new Scanner(System.in);
    
    private int amount;
    private double price;
    private String product;
    private HashMap <String, Double> productsPrice;
    private HashMap <String, Integer> productAmount;
    private ArrayList<ArrayList<String>> discounts;

    public Billing(String selectedRestaurant){
        this.selectedRestaurant = selectedRestaurant;
    }

    public Billing(int amount, double price, String product){
        this.amount = amount;
        this.price = price;
        this.product = product;
        productsPrice = new HashMap<>();
        productAmount = new HashMap<>();
        this.discounts = new ArrayList<>();
    }

    public void readDiscounts() throws IOException{
        //List<String>
        //Map<String,Double> 
        //List<ArrayList<String>>

        List<String> txtArray = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("Discounts.txt"))) {
            for (String line; (line =  br.readLine()) != null;){
                txtArray.add(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("The file could not be found");
                e.printStackTrace();
        } 
    
        /*System.out.println(txtArray);
		for(int i=0; i < txtArray.size(); i++){
			
			String preDiscounts = txtArray.get(i);
			String [] preDiscountsSplit = preDiscounts.split(",");
			ArrayList<String> temp = new ArrayList<>(Arrays.asList(preDiscountsSplit));
			discounts.add(temp);

            try {
        	// load the data from file into an array list.
            /*
            FileReader fr = new FileReader("Discounts.txt");
            BufferedReader br = new BufferedReader(fr) {
            String input = br.readLine();
            textArray.add(input);
            }
            
    
            BufferedReader br = new BufferedReader(new FileReader("Discounts.txt"));{
                for (String line; (line =  br.readLine()) != null;){
                    txtArray.add(line);
                }
            } catch (FileNotFoundException e) {
                System.out.println("The file could not be found");
                e.printStackTrace();
            }
            finally {
            br.close();  
            }
		
		}
    
        List<String> txtArrayL = new ArrayList<>();
        try {
        	// load the data from file into an array list.
        	txtArrayL = Files.readAllLines(Paths.get("Discounts.txt"));

        } catch (FileNotFoundException e) {
            System.out.println("The file could not be found");
            e.printStackTrace();
        }
        List<String> discounts = new ArrayList<>();
		for(int i=0; i < txtArrayL.size(); i++){
			
			String preDiscounts = txtArrayL.get(i);
			String [] preDiscountsSplit = preDiscounts.split(",");
            ArrayList<String> temp = new ArrayList<>(Arrays.asList(preDiscountsSplit));
            discounts.addAll(temp);
        
            for (int j = 0; i < discounts.size(); j++ ){
                String cleanedNum = temp.get(j).replaceAll("^0-9,$", "");
                discounts.add(cleanedNum);
                System.out.println(cleanedNum);
            }
        }
        
        HashMap<String, Double> discountsValue = new HashMap<>();
        int i = 0;
        while ( i < (discounts.size() - 1)){
            String range = (discounts.get(i) + "-" + discounts.get(i + 1));
            Double valueDisc = Double.parseDouble(discounts.get(i + 2));
            discountsValue.put(range, valueDisc);
            i = i + 
        }*/

        //return discountsValue;
        //return discounts;
    }

    /*public void selectMenus() throws IOException {
        String selRest = getSelectedRestaurant();
        Restaurants2 r = new Restaurants2();
        PrintStream out = System.out;
        String lines = "-".repeat(54);
        int selection;

        java.util.List<ArrayList<String>> restList = List.copyOf(r.getRestaurantL());
        ArrayList<String> restaurant = new ArrayList<>();
            for (int i = 0; i < restList.size(); i++){
                if (restList.get(i).get(0).matches(selRest)){
                    restaurant.addAll(restList.get(i));
                }
            }
        List<String> productList = new ArrayList<>();

        HashMap<String,Double> menuPricesMap = new HashMap<>();
        for (int i = 2; i < restaurant.size(); i++){
            String menu = restaurant.get(i).replaceAll("[-$].*","");
            String prices = restaurant.get(i).replaceAll("^.*[-$]","");
            menuPricesMap.put(menu, Double.parseDouble(prices));
            productList.add(menu);
        }

        AtomicInteger i = new AtomicInteger(1);
        do{
        out.println(lines);
        out.println("> Select a food item from " + selectedRestaurant);
        out.println(lines);

        menuPricesMap.forEach ((key, value) -> {
            int number = i.getAndIncrement();
            out.printf("   %-1d)%-33s$%4.2f%n", number, key, value);
            productList.add(key);
        });
        out.println("   " + i.get() + ") No more");

        out.print("Please select: ");
        selection = (Integer.parseInt(sc.nextLine()) - 1);
        } while (selection != i.get());

        out.print("Please enter amount: ");
        amount = Integer.parseInt(sc.nextLine());
        setAmount(amount);
        product = productList.get(selection);
        setProduct(product);
        price = menuPricesMap.get(productList.get(selection));
        setPrice(price);
        
        calculations(product, price, amount);
    }*/

    public void calculations(){   
        String productAdd = getProduct();
        double itemPriceAdd = getPrice();
        int amountAdd = getAmount();

        productsPrice.put(productAdd, itemPriceAdd);
        productAmount.put(productAdd, amountAdd);

    }

    /*public void totalBilling() {
        double totalAmount = 0.00;
        double deliveryFee = totalAmount * 
        double costPerProd = 0.00;

    }*/

    /**
     * @return String return the selectedRestaurant
     */
    public String getSelectedRestaurant() {
        return selectedRestaurant;
    }

    /**
     * @param selectedRestaurant the selectedRestaurant to set
     */
    public void setSelectedRestaurant(String selectedRestaurant) {
        this.selectedRestaurant = selectedRestaurant;
    }

    /**
     * @return int return the amount
     */
    public int getAmount() {
        return amount;
    }

    /**
     * @param amount the amount to set
     */
    public void setAmount(int amount) {
        this.amount = amount;
    }

    /**
     * @return double return the price
     */
    public double getPrice() {
        return price;
    }

    /**
     * @param price the price to set
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * @return String return the product
     */
    public String getProduct() {
        return product;
    }

    /**
     * @param product the price to set
     */
    public void setProduct(String product) {
        this.product = product;
    }
    public static void main(String[] args) throws IOException{
		Billing b = new Billing(selectedRestaurant);
		System.out.println();
    	//System.out.println(b.readDiscounts());
		b.readDiscounts();
		  
    }
}

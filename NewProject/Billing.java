import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Billing {
    private String selectedRestaurant;
    /*private int amount;
    private double price;
    private String product;
    private HashMap <String, Double> productsPrice;
    private HashMap <String, Integer> productAmount;*/
    private double deliveryFee;
    private double totalProducts;
    private double discount;
    private double discountDelivFee;
    //private ArrayList<String> totalPerProdList;

    public Billing(String selectedRestaurant){
        this.selectedRestaurant = selectedRestaurant;
        //this.totalPerProdList = new ArrayList<>();
    }

    /*public Billing(int amount, double price, String product){
        calculations();
        this.amount = amount;
        this.price = price;
        this.product = product;
        productsPrice = new HashMap<>();
        productAmount = new HashMap<>();

    }*/

    public Billing(String selectedRestaurant, double deliveryFee, 
    double totalProducts, double discount, double discountDelivFee) throws IOException{ 
        //calculations();
        createBilling();
        this.selectedRestaurant = selectedRestaurant;
        this.deliveryFee = deliveryFee;
        this.totalProducts = totalProducts;
        this.discount = discount;
        this.discountDelivFee = discountDelivFee;
    }
    
    // Processes the information from the discount document and puts it into a hashmap.
    private Map<String, Double> readDiscounts() throws IOException{

        List<String> txtArray = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("Discounts.txt"))) {
            for (String line; (line =  br.readLine()) != null;){
                txtArray.add(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("The file could not be found");
                e.printStackTrace();
        } 
        ArrayList<ArrayList<String>> discounts = new ArrayList<>();
        for (int i = 0; i < txtArray.size(); i++ ){
            String cleanedNum = (txtArray.get(i)).replaceAll("[^0-9,$]", "");
            String [] array = cleanedNum.split(",");
            ArrayList<String> temp = new ArrayList<>(Arrays.asList(array));
            discounts.add(temp);
        }
        
        HashMap<String, Double> discountsValue = new HashMap<>();
        int size = discounts.size();
        for (int i = 0; i < (size - 1); i++){
            String range = ("from value " + discounts.get(i).get(0) + "-" + discounts.get(i).get(1));
            Double valueDisc = Double.parseDouble((discounts.get(i).get(2)))/100;
            discountsValue.put(range, valueDisc);
        }
        String delivery = "Delivery cost";
        Double deliveryPerCent = 2.5/100;
        discountsValue.put(delivery, deliveryPerCent);

        return discountsValue;
    }

    // Receives the product selection from the Driver Class, and stores it in two hashmaps.
    /*private void calculations(){ 
        productsPrice.put(this.product, this.price);
        productAmount.put(this.product, this.amount);
    }*/

    // Processes the user input stored in the hashmaps, and creates an ArrayList with the
    // information of the bill for a selected restaurant.
    private void createBilling() throws IOException {
        HashMap<String,Double> discountMap = new HashMap<>();
        discountMap.putAll(readDiscounts());
        //this.totalProducts = 0.00;
        double totalPurchaseRest = 0.00;

        /*HashMap <String, Double> productsPrice = new HashMap<>();
        HashMap <String, Integer> productAmount = new HashMap<>();
        productsPrice.put(this.product, this.price);
        productAmount.put(this.product, this.amount);
        
        productsPrice.forEach ((key, value) -> {
            int numProd;
            double costPerProduct;
            if (productAmount.containsKey(key)){
                numProd = productAmount.get(key);
                costPerProduct = value * numProd;
                this.totalPerProdList.add(Double.toString(numProd));
                this.totalPerProdList.add(key);
                this.totalPerProdList.add(Double.toString(costPerProduct));
                this.totalProducts += costPerProduct;
            } else {
                numProd = 0;
                costPerProduct = 0;
                this.totalPerProdList.add(Double.toString(numProd));
                this.totalPerProdList.add(key);
                this.totalPerProdList.add(Double.toString(costPerProduct));
                this.totalProducts += costPerProduct;
            }
            
        });*/


        this.deliveryFee = totalProducts * discountMap.get("Delivery cost");

        totalPurchaseRest = totalProducts + this.deliveryFee;
        
        if (totalPurchaseRest < 10.00){
            this.discount = totalProducts * discountMap.get("from value 0-10");
            this.discountDelivFee = this.deliveryFee * discountMap.get("from value 0-10");
        } 
        else if (10.00 <= totalPurchaseRest && totalPurchaseRest < 20.00){
            this.discount = totalProducts * discountMap.get("from value 10-20");
            this.discountDelivFee = this.deliveryFee * discountMap.get("from value 10-20");
        }
        else if (20.00 <= totalPurchaseRest && totalPurchaseRest < 30.00){
            this.discount = totalProducts * discountMap.get("from value 20-30");
            this.discountDelivFee = this.deliveryFee * discountMap.get("from value 20-30");
        }
        else{
            this.discount = totalProducts * discountMap.get("from value 30-");
            this.discountDelivFee = this.deliveryFee * discountMap.get("from value 20-30");
        }
    }
    
    public String getSelectedRestaurant() {
        return selectedRestaurant;
    }
    /*public double getPrice() {
        return price;
    }
    public String getProduct() {
        return product;
    }
    public int getAmount() {
        return amount;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void setProduct(String product) {
        this.product = product;
    }
    public void setAmount(int amount) {
        this.amount = amount;
    }*/
    public double getDeliveryFee() {
        return deliveryFee;
    }
    public double getTotalProducts() {
        return totalProducts;
    }
    public double getDiscount() {
        return discount;
    }
    public double getDiscountDelivFee() {
        return discountDelivFee;
    }
    /*public List<String> getTotalPerProdList() {
        return totalPerProdList;
    }*/
}

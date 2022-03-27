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
    //private static Scanner sc = new Scanner(System.in);
    private String selectedRestaurant;
    private int amount;
    private double price;
    private String product;
    private HashMap <String, Double> productsPrice;
    private HashMap <String, Integer> productAmount;

    public Billing(String selectedRestaurant){
        this.selectedRestaurant = selectedRestaurant;
    }

    public Billing(int amount, double price, String product) throws IOException{
        calculations();
        totalBilling();
        this.amount = amount;
        this.price = price;
        this.product = product;
        productsPrice = new HashMap<>();
        productAmount = new HashMap<>();
    }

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
        System.out.println(discounts);
        
        HashMap<String, Double> discountsValue = new HashMap<>();
        int size = discounts.size();
        for (int i = 0; i < (size - 1); i++){
            String range = ("from value " + discounts.get(i).get(0) + "-" + discounts.get(i).get(1));
            Double valueDisc = Double.parseDouble((discounts.get(i).get(2)))/100;
            discountsValue.put(range, valueDisc);
        }
        String delivery = "Delivery cost";
        //String delivPerCent = (discounts.get(size - 1).get(0)) + "," + (discounts.get(size - 1).get(1));
        Double deliveryPerCent = 2.5/100;
        discountsValue.put(delivery, deliveryPerCent);

        return discountsValue;
    }

    private void calculations(){   
        String productAdd = getProduct();
        double itemPriceAdd = getPrice();
        int amountAdd = getAmount();

        productsPrice.put(productAdd, itemPriceAdd);
        productAmount.put(productAdd, amountAdd);

    }

    private void totalBilling() throws IOException {
        ArrayList<Double> totalPerProd = new ArrayList<>();
        ArrayList <String> eachOrder = new ArrayList<>();
        HashMap<String,Double> discountMap = new HashMap<>();
        discountMap.putAll(readDiscounts());
        double dFee;
        double totalAm = 0.00;
        double discount;
        Double totalPurchase = 0.00;
        
        eachOrder.add(getSelectedRestaurant());

        productsPrice.forEach ((key, value) -> {
             int numProd = getProductAmount().get(key);
            double totalProduct = value * numProd;
            totalPerProd.add(totalProduct);
            eachOrder.add(Integer.toString(numProd));
            eachOrder.add(key);
            eachOrder.add(Double.toString(totalProduct));
        });
        
        for (int i = 0; i < totalPerProd.size(); i++){
            totalAm = totalAm + totalPerProd.get(i);
        }
    
        dFee = totalAm * discountMap.get("Delivery cost");
        eachOrder.add(Double.toString(totalAm));
        eachOrder.add(Double.toString(dFee));
        

        //Code for adding the values of all the totalAmounts for each rest.

        if (totalPurchase < 10.00){
            discount = totalPurchase * discountMap.get("from value 0-10");
        } 
        else if (10.00 <= totalPurchase && totalPurchase < 20.00){
            discount = totalPurchase * discountMap.get("from value 10-20");
        }
        else if (20.00 <= totalPurchase && totalPurchase < 30.00){
            discount = totalPurchase * discountMap.get("from value 20-30");
        }
        else{
            discount = totalPurchase * discountMap.get("from value 30-");
        }
        
        eachOrder.add(discount);
        
    }

    public Map<String, Double> getProductPrice() {
        return productsPrice;
    }
    public Map<String, Integer> getProductAmount() {
        return productAmount;
    }
    public String getSelectedRestaurant() {
        return selectedRestaurant;
    }
    public void setSelectedRestaurant(String selectedRestaurant) {
        this.selectedRestaurant = selectedRestaurant;
    }
    public int getAmount() {
        return amount;
    }
    public void setAmount(int amount) {
        this.amount = amount;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public String getProduct() {
        return product;
    }
    public void setProduct(String product) {
        this.product = product;
    }
    /*public static void main(String[] args) throws IOException{
		Billing b = new Billing(selectedRestaurant);
		System.out.println();
    	//System.out.println(b.readDiscounts());
		b.readDiscounts();
		  
    }
    public HashMap <String, Double> getProductsPrice() {
        return productsPrice;
    }*/
    public void setProductsPrice(HashMap <String, Double> productsPrice) {
        this.productsPrice = productsPrice;
    }
    public void setProductAmount(HashMap <String, Integer> productAmount) {
        this.productAmount = productAmount;
    }

}

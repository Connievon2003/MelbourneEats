import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class Billing {
    //private static Scanner sc = new Scanner(System.in);
    private static String selectedRestaurant;
    private int amount;
    private double price;
    private String product;
    private HashMap <String, Double> productsPrice;
    private HashMap <String, Integer> productAmount;
    private HashMap<String, Double> costPerProd;
    private double totalAmount;
    private double deliveryFee;
    private double totalDiscount;

    public Billing(String selectedRestaurant){
        this.selectedRestaurant = selectedRestaurant;
    }

    public Billing(int amount, double price, String product){
        calculations();
        this.amount = amount;
        this.price = price;
        this.product = product;
        productsPrice = new HashMap<>();
        productAmount = new HashMap<>();
    }

    public Billing() throws IOException{
        totalBilling();
        costPerProd = new HashMap<>();
        this.totalAmount = totalAmount;
        this.deliveryFee = deliveryFee;
        this.totalDiscount = totalDiscount;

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

    public void totalBilling() throws IOException {
        //readDiscounts();
        HashMap<String,Double> discountMap = new HashMap<>();
        discountMap.putAll(readDiscounts()); 
        double totalAm = 0.00;
        double dFee;
        double discount;

        getProductPrice().forEach ((key, value) -> {
            int numprod = getProductAmount().get(key);
            double totalProduct = value * numprod; 
            costPerProd.put(key,totalProduct);
        });

        for (Entry<String, Double> set : costPerProd.entrySet()) {
            this.totalAmount = this.totalAmount + set.getValue();
        }

        dFee = totalAmount * discountMap.get("Delivery cost");

        if (totalAm < 10.00){
            discount = totalAm * discountMap.get("from value 0-10");
        } 
        else if (10.00 <= totalAm && totalAm < 20.00){
            discount = totalAm * discountMap.get("from value 10-20");
        }
        else if (20.00 <= totalAm && totalAm < 30.00){
            discount = totalAm * discountMap.get("from value 20-30");
        }
        else{
            discount = totalAm * discountMap.get("from value 30-");
        }
        
        setTotalAmount(totalAm);
        setDeliveryFee(dFee);
        setTotalDiscount(discount);
        
    }
    public Map<String, Double> getCostPerProd() {
        return costPerProd;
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
		  
    }*/

    public HashMap <String, Double> getProductsPrice() {
        return productsPrice;
    }
    public void setProductsPrice(HashMap <String, Double> productsPrice) {
        this.productsPrice = productsPrice;
    }
    public void setProductAmount(HashMap <String, Integer> productAmount) {
        this.productAmount = productAmount;
    }
    public void setCostPerProd(HashMap<String, Double> costPerProd) {
        this.costPerProd = costPerProd;
    }
    public double getTotalAmount() {
        return totalAmount;
    }
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
    public double getDeliveryFee() {
        return deliveryFee;
    }
    public void setDeliveryFee(double deliveryFee) {
        this.deliveryFee = deliveryFee;
    }
    public double getTotalDiscount() {
        return totalDiscount;
    }
    public void setTotalDiscount(double totalDiscount) {
        this.totalDiscount = totalDiscount;
    }

}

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
    private int amount;
    private double price;
    private String product;
    private HashMap <String, Double> productsPrice;
    private HashMap <String, Integer> productAmount;
    ArrayList <String> eachOrder;

    public Billing(String selectedRestaurant) throws IOException{
        this.selectedRestaurant = selectedRestaurant;
        eachOrder = new ArrayList<>();
    }

    public Billing(int amount, double price, String product) throws IOException{
        calculations();
        createBilling();
        this.amount = amount;
        this.price = price;
        this.product = product;
        productsPrice = new HashMap<>();
        productAmount = new HashMap<>();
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

    // Receives the product selection from the Driver Class, and stores it in two hashmaps.
    private void calculations(){   
        String productAdd = getProduct();
        double itemPriceAdd = getPrice();
        int amountAdd = getAmount();

        productsPrice.put(productAdd, itemPriceAdd);
        productAmount.put(productAdd, amountAdd);
    }

    // Processes the user input stored in the hashmaps, and creates an ArrayList with the
    // information of the bill for a selected restaurant.
    private void createBilling() throws IOException {
        ArrayList<Double> totalPerProdL = new ArrayList<>();
        HashMap<String,Double> discountMap = new HashMap<>();
        discountMap.putAll(readDiscounts());
        double dFee;
        double totalProducts = 0.00;
        double discount;
        double discountDFee = 0.00;
        double totalPurchaseRest = 0.00;
        
        eachOrder.add(getSelectedRestaurant());

        productsPrice.forEach ((key, value) -> {
            int numProd = productAmount.get(key);
            double totalPerProduct = value * numProd;
            totalPerProdL.add(totalPerProduct);
            eachOrder.add(Integer.toString(numProd));
            eachOrder.add(key);
            eachOrder.add(Double.toString(totalPerProduct));
        });
        
        for (int i = 0; i < totalPerProdL.size(); i++){
            totalProducts += totalPerProdL.get(i);
        }

        dFee = totalProducts * discountMap.get("Delivery cost");
        eachOrder.add(Double.toString(dFee));
        eachOrder.add(Double.toString(totalProducts));

        totalPurchaseRest = totalProducts + dFee;
        
        if (totalPurchaseRest < 10.00){
            discount = totalProducts * discountMap.get("from value 0-10");
            discountDFee = dFee * discountMap.get("from value 0-10");
        } 
        else if (10.00 <= totalPurchaseRest && totalPurchaseRest < 20.00){
            discount = totalProducts * discountMap.get("from value 10-20");
            discountDFee = dFee * discountMap.get("from value 10-20");
        }
        else if (20.00 <= totalPurchaseRest && totalPurchaseRest < 30.00){
            discount = totalProducts * discountMap.get("from value 20-30");
            discountDFee = dFee * discountMap.get("from value 20-30");
        }
        else{
            discount = totalProducts * discountMap.get("from value 30-");
            discountDFee = dFee * discountMap.get("from value 20-30");
        }
        
        eachOrder.add(Double.toString(discount));
        eachOrder.add(Double.toString(discountDFee));
    }
    
    public String getSelectedRestaurant() {
        return selectedRestaurant;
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
    public List<String> getEachOrder(){
        return eachOrder;
    }

}

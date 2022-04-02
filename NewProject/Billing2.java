import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Billing2 {
    private String selectedRestaurant;
    private double deliveryFee;
    private double totalProducts;
    private double discount;
    private double discountDelivFee;
    private int totalPerProdListSize;

    public Billing2(String selectedRestaurant){
        this.selectedRestaurant = selectedRestaurant;
    }

    public Billing2(String selectedRestaurant, double deliveryFee, 
    double totalProducts, double discount, double discountDelivFee) throws IOException{ 
        try {
        	createBilling();
        } catch (FileNotFoundException e) {
            System.out.println("The file could not be found");
            e.printStackTrace();
        }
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

    private void createBilling() throws IOException {
        HashMap<String,Double> discountMap = new HashMap<>();
        try{
            discountMap.putAll(readDiscounts());
        } catch (FileNotFoundException e){
            System.out.println("The file could not be found");
                e.printStackTrace();
        }
        Orders o = new Orders(selectedRestaurant);
        List<String> totalPerProdList = List.copyOf(o.getTotalPerProdList());
        this.totalProducts = 0.00;
        double totalPurchaseRest = 0.00;

        int i = 0;
        while (i < totalPerProdList.size()){
            this.totalProducts += Double.parseDouble(totalPerProdList.get(i + 2));
            i = i + 3;
        }

        this.deliveryFee = this.totalProducts * discountMap.get("Delivery cost");

        totalPurchaseRest = this.totalProducts + this.deliveryFee;
        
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
    public int getTotalPerProdListSize() {
        return totalPerProdListSize;
    }
}

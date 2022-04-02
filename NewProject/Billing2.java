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
    private ArrayList<String> eachBilling;

    public Billing2(String selectedRestaurant) throws IOException{
        this.selectedRestaurant = selectedRestaurant;
        this.eachBilling = new ArrayList<>();
        try {
        	createBilling();
        } catch (FileNotFoundException e) {
            System.out.println("The file could not be found");
            e.printStackTrace();
        }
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
        this.eachBilling.add(this.selectedRestaurant);
        Orders o = new Orders(selectedRestaurant);
        List<String> totalPerProdList = List.copyOf(o.getTotalPerProdList());
        this.totalProducts = 0.00;
        double totalPurchaseRest = 0.00;

        int i = 0;
        while (i < totalPerProdList.size()){
            totalProducts += Double.parseDouble(totalPerProdList.get(i + 2));
            i = i + 3;
        }

        deliveryFee = this.totalProducts * discountMap.get("Delivery cost");
        eachBilling.add(Double.toString(deliveryFee));
        eachBilling.add(Double.toString(totalProducts));

        totalPurchaseRest = totalProducts + deliveryFee;
        
        if (totalPurchaseRest < 10.00){
            discount = totalProducts * discountMap.get("from value 0-10");
            discountDelivFee = deliveryFee * discountMap.get("from value 0-10");
        } 
        else if (10.00 <= totalPurchaseRest && totalPurchaseRest < 20.00){
            discount = totalProducts * discountMap.get("from value 10-20");
            discountDelivFee = deliveryFee * discountMap.get("from value 10-20");
        }
        else if (20.00 <= totalPurchaseRest && totalPurchaseRest < 30.00){
            discount = totalProducts * discountMap.get("from value 20-30");
            discountDelivFee = deliveryFee * discountMap.get("from value 20-30");
        }
        else{
            discount = totalProducts * discountMap.get("from value 30-");
            discountDelivFee = deliveryFee * discountMap.get("from value 20-30");
        }
        this.eachBilling.add(Double.toString(discount));
        this.eachBilling.add(Double.toString(discountDelivFee));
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

    /**
     * @param selectedRestaurant the selectedRestaurant to set
     */
    public void setSelectedRestaurant(String selectedRestaurant) {
        this.selectedRestaurant = selectedRestaurant;
    }

    /**
     * @param deliveryFee the deliveryFee to set
     */
    public void setDeliveryFee(double deliveryFee) {
        this.deliveryFee = deliveryFee;
    }

    /**
     * @param totalProducts the totalProducts to set
     */
    public void setTotalProducts(double totalProducts) {
        this.totalProducts = totalProducts;
    }

    /**
     * @param discount the discount to set
     */
    public void setDiscount(double discount) {
        this.discount = discount;
    }

    /**
     * @param discountDelivFee the discountDelivFee to set
     */
    public void setDiscountDelivFee(double discountDelivFee) {
        this.discountDelivFee = discountDelivFee;
    }

    /**
     * @param totalPerProdListSize the totalPerProdListSize to set
     */
    public void setTotalPerProdListSize(int totalPerProdListSize) {
        this.totalPerProdListSize = totalPerProdListSize;
    }

    /**
     * @return ArrayList<String> return the eachBill
     */
    public List<String> getEachBilling() {
        return eachBilling;
    }

    /**
     * @param eachBill the eachBill to set
     */
    public void setEachBilling(List<String> eachBill) {
        this.eachBilling = (ArrayList<String>) eachBill;
    }

}

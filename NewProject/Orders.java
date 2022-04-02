import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Orders {
    private String selectedRestaurant;
    private int amount;
    private double price;
    private String product;
    private ArrayList<String> totalPerProdList;
    private boolean exit;

    public Orders(String selectedRestaurant){
        this.selectedRestaurant = selectedRestaurant;
        this.totalPerProdList = new ArrayList<>();
    }

    public Orders(int amount, double price, String product){
        calculations();
        this.amount = amount;
        this.price = price;
        this.product = product;
        this.totalPerProdList = new ArrayList<>();
    }

    // Receives the product selection from the Driver Class, and stores it in two hashmaps.
    // Then it creates an ArrayList with the order and the total value for each product.
    private void calculations(){ 
        HashMap <String, Double> productsPrice = new HashMap<>();
        HashMap <String, Integer> productAmount = new HashMap<>();
        
        while (!isExit()){
            productsPrice.put(getProduct(), getPrice());
            productAmount.put(getProduct(), getAmount());
        }
       
        productsPrice.forEach ((key, value) -> {
            int numProd;
            double costPerProduct;

            if (productAmount.containsKey(key)){
                numProd = productAmount.get(key);
                costPerProduct = value * numProd;
                this.totalPerProdList.add(Double.toString(numProd));
                this.totalPerProdList.add(key);
                this.totalPerProdList.add(Double.toString(costPerProduct));

            } else {
                numProd = 0;
                costPerProduct = 0;
                this.totalPerProdList.add(Double.toString(numProd));
                this.totalPerProdList.add(key);
                this.totalPerProdList.add(Double.toString(costPerProduct));
            }
            
        });
    }

    public double getPrice() {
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
    }
    public List<String> getTotalPerProdList() {
        return totalPerProdList;
    }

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
     * @param totalPerProdList the totalPerProdList to set
     */
    public void setTotalPerProdList(List<String> totalPerProdList) {
        this.totalPerProdList = (ArrayList<String>) totalPerProdList;
    }


    /**
     * @return boolean return the exit
     */
    public boolean isExit() {
        return exit;
    }

    /**
     * @param exit the exit to set
     */
    public void setExit(boolean exit) {
        this.exit = exit;
    }

}

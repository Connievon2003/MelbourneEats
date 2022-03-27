import java.io.IOException;
import java.io.PrintStream;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class DriverClass2 {
    private static Scanner sc = new Scanner(System.in);
    private int amount;
    private double price;
    private String product;
    
    public static void mainMenu() throws IOException{
        PrintStream out = System.out;
        int selection;
        do {
            // display menu options, loops until information is saved.
            String lines = "-".repeat(54);
            
            out.println(lines);
            out.println("> Select from main menu");
            out.println(lines);
            out.println("   1) Browse by category");
            out.println("   2) Search by restaurant");
            out.println("   3) Checkout");
            out.println("   4) Exit");
            out.print("Please select: ");
            selection = Integer.parseInt(sc.nextLine());

            switch (selection) {
                case 1:
                    searchCat();
                    break;
                case 2:
                    searchByRest();
                    break;
                case 3:
                    System.out.println("still no checkout");;
                    break;
                case 4:
                    out.println("Exiting the program...");
                    break;      
                default:
                    out.println("Please select a valid menu option.");
            }

        } while (selection != 4);
        sc.close();
    }

    public static void searchCat() throws IOException{
        
        PrintStream out = System.out;
        int selection;
        
        String option = "";
        String lines = "-".repeat(54);
        out.println(lines);
        out.println("> Select by category");
        out.println(lines);
        out.println("   1) Restaurant");
        out.println("   2) Cafe");
        out.println("   3) Fast food");
        out.println("   4) Go to main menu");
        out.print("Please select: ");
        selection = Integer.parseInt(sc.nextLine());

        if (selection == 1) {
            option = "Restaurant";
        }else if (selection == 2) {
            option = "Cafe";
        }else if (selection == 3) {
            option = "Fastfood";
        }else if (selection == 4) {
            mainMenu();
        }else{
            out.println("Please select a valid menu option.");
        }

        out.println(lines);
        out.println("> Select from restaurant list");
        out.println(lines);
        selectRestCat(option);
            
    }

    public static void selectRestCat(String option) throws IOException{
        Restaurants2 r = new Restaurants2();
        Map<String,String> catMap = new HashMap<>();
        catMap.putAll(r.getRestCategoriesMap());
        int selection;
        
        AtomicInteger i = new AtomicInteger(1);
        List<String> restNamesPositions = new ArrayList<>();
        catMap.forEach ((key, value) -> {
            if (Objects.equals(value, option)){
                System.out.println("   " + i.getAndIncrement() + ") " + key);
                restNamesPositions.add(key);
            }
        });
        System.out.println("   " + i.get() + ") Go To main menu");

        System.out.print("Please select: ");
        selection = (Integer.parseInt(sc.nextLine()) - 1);
        if (selection < i.get()){
            restMenus(restNamesPositions.get(selection));
        }
        else if (selection == i.get()){
            mainMenu();
        }
        else {
            System.out.println("Please select a number from the available options");
        }
    }

    public static void searchByRest() throws IOException{
        Restaurants2 r = new Restaurants2();
        
        java.util.List<String> restNames = List.copyOf(r.getRestNames());

        String option;
        int selection;  
        PrintStream out = System.out;
        String lines = "-".repeat(54);

        out.print("Please enter a restaurant name: ");
        option = sc.nextLine();

        out.println(lines);
        out.println("> Select from matching list");
        out.println(lines);

        ArrayList<String> restNamesPositions = new ArrayList<>();
        AtomicInteger i = new AtomicInteger(1);
        //Pattern pattern = Pattern.compile(option,Pattern.CASE_INSENSITIVE);
        for(String names : restNames){
            if (names.contains(option)){
            //if(pattern.matcher(names).find()){
                out.println("   " + i.getAndIncrement() + ") " + names);
                restNamesPositions.add(names);
            }
        }
        out.println("   " + i.get() + ") Go to main menu");
        out.print("Please select: ");
        selection = (Integer.parseInt(sc.nextLine()) - 1);
        if (selection < i.get()){
            restMenus(restNamesPositions.get(selection));
        }
        else if (selection == i.get()){
            mainMenu();
        }
        else {
            System.out.println("Please select a number from the options");
        }
        
    }
    
    public static void restMenus(String selectedRestaurant) throws IOException {
        
        Restaurants2 r = new Restaurants2();
        Billing b = new Billing(selectedRestaurant);
        java.util.List<ArrayList<String>> restList = List.copyOf(r.getRestaurantL());
        PrintStream out = System.out;
        String lines = "-".repeat(54);
        int selection;
        int amount;
        Double itemPrice;
        String product;

        ArrayList<String> restaurant = new ArrayList<>();
        HashMap<String,Double> menuPricesMap = new HashMap<>();
        for (int i = 0; i < restList.size(); i++){
            if (restList.get(i).get(0).matches(selectedRestaurant)){
                restaurant.addAll(restList.get(i));
            }
        }
        List<String> productList = new ArrayList<>();

        for (int i = 2; i < restaurant.size(); i++){
            String menu = restaurant.get(i).replaceAll("[-$].*","");
            Double prices = Double.parseDouble(restaurant.get(i).replaceAll("^.*[-$]",""));
            menuPricesMap.put(menu,prices);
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
        out.print("Please enter amount: ");
        amount = Integer.parseInt(sc.nextLine());
        
        } while (selection != i.get());

        if (selection == i.get()){
            mainMenu();
        }

        itemPrice = menuPricesMap.get(productList.get(selection));
        product = productList.get(selection);
        
        b.setPrice(itemPrice);    
        b.setProduct(product);
        b.setAmount(amount);
    }

    /*public static void checkout(int amount, double price, String product) throws IOException{
        Billing b = new Billing(amount, price, product);
        b.totalBilling();
    }*/

    public static void checkout(int amount, double price, String product) throws IOException{
        Billing b = new Billing(amount, price, product);
        //b.totalBilling(amount, price, product);
        double orderPrice;
        double deliveryFee;
        double discount;
        double totalFinal;

        String lines = "-".repeat(54);
        System.out.println(lines);
        System.out.println("You have ordered the following items");
        System.out.println(lines);

        /* Loop over RestaurantObject ArrayList
           RestaurantName
         * hashMap amount  hashMap product         $totalProduct
         * deliveryFee
         */

        /*orderprice = sum totalProduct all rest
          delivery fee = sum deliveryFee all rest
          discount
          Total to pay = (orderprice + deliveryfee) - discount
         * 
         */

        System.out.println(lines);
        System.out.printf("%-20s$%18.2f%n", "Order price:", orderPrice);
        System.out.printf("%-20s$%18.2f%n", "Delivery Fee:", deliveryFee);
        System.out.printf("%-20s$%18.2f%n", "You have saved:", discount);
        System.out.printf("%-20s$%18.2f%n", "Total amount to pay:", totalFinal);
        System.out.println(lines);
        System.out.println("Thanks for ordering with Melbourne Eats. Enjoy your meal.");
        

        
    }

    public static void main(String[] args) throws IOException{
        System.out.println();
        System.out.println("Welcome to Melbourne Eats");
        mainMenu();
        
    }
    
}

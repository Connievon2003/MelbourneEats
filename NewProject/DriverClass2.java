import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

public class DriverClass2 {
    private static Scanner sc = new Scanner(System.in);
    private static List<List<Billing2>> finalBill = new ArrayList<>();
    private static List<List<String>> totalPerProdL = new ArrayList<>();
    
    // Opens the program with a selection for the user to start using the interface.
    public static void mainMenu() throws IOException{
        PrintStream out = System.out;
        String input;
        int selection = 0;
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
            input = sc.nextLine();
            try {
                selection = Integer.valueOf(input);
            } catch (NumberFormatException e) {
                while (selection < 1 && selection > 4){
                    System.out.println("Error, please enter a number between 1 and 4");
                    System.out.println();
                }
                System.out.println("Error, please enter a number between 1 and 4");
                System.out.println();
            }

            switch (selection) {
                case 1:
                    try {
                        searchCat();
                    } catch (FileNotFoundException e) {
                        System.out.println("The file could not be found");
                        e.printStackTrace();
                    }
                    break;
                case 2:
                    try {
                        searchByRest();
                    } catch (FileNotFoundException e) {
                        System.out.println("The file could not be found");
                        e.printStackTrace();
                    }
                    break;
                case 3:
                        checkout();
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

    // Requests information from the user selecting a type of food service to purchase from.
    public static void searchCat() throws IOException{
        
        PrintStream out = System.out;
        String input;
        int selection = 0;
        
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
        
        input = sc.nextLine();
            try {
                selection = Integer.valueOf(input);
            } catch (NumberFormatException e) {
                while (selection < 1 && selection > 4){
                    System.out.println("Error, please enter a number between 1 and 4");
                    System.out.println();
                }
                System.out.println("Error, please enter a number between 1 and 4");
                System.out.println();
            }

        if (selection == 1) {
            option = "Restaurant";
        }else if (selection == 2) {
            option = "Cafe";
        }else if (selection == 3) {
            option = "Fastfood";
        }else if (selection == 4) {
            try {
                mainMenu();
            } catch (FileNotFoundException e) {
                System.out.println("The file could not be found");
                e.printStackTrace();
            }
        }else{
            out.println("Please select a valid menu option.");
        }

        out.println(lines);
        out.println("> Select from restaurant list");
        out.println(lines);
        selectRestCat(option);   
    }

    // Receives selection from searchCat(), and finds the restaurants that fall into the 
    // category. Prints a list of the selected restaurants and receives order details.
    public static void selectRestCat(String option) throws IOException{
        Restaurants r = new Restaurants();
        Map<String,String> catMap = new HashMap<>();
        catMap.putAll(r.getRestCategoriesMap());
        String input;
        int selection = 0;
        
        List<String> restNamesPositions = new ArrayList<>();
        Iterator<Entry<String, String>> newIterator = catMap.entrySet().iterator();

        // Selects all the restaurants that fall in the category selected in searchCat().
        int i = 1;
        while (newIterator.hasNext()) {
            Entry<String, String> iterMap = newIterator.next();
                Pattern pattern = Pattern.compile(option,Pattern.CASE_INSENSITIVE);
                if (pattern.matcher(iterMap.getValue()).find()){
                    System.out.println("   " + i + ") " + iterMap.getKey());
                    restNamesPositions.add(iterMap.getKey());
                    i++;
                }
            
            }
        System.out.println("   " + i + ") Go To main menu");

        int listSize = restNamesPositions.size();
        System.out.print("Please select: ");
        input = sc.nextLine();
            try {
                selection = Integer.valueOf(input);
            } catch (NumberFormatException e) {
                while (selection < 1 && selection > i){
                    System.out.println("Error, please enter a number between 1 and " + i);
                    System.out.println();
                }
                System.out.println("Error, please enter a number between 1 and " + i);
                System.out.println();
            }
        selection = selection - 1;

        if (selection < listSize){
            try {
                restMenus(restNamesPositions.get(selection));
            } catch (FileNotFoundException e) {
                System.out.println("The file could not be found");
                e.printStackTrace();
            }
            
        }
        else if (selection == listSize){
            try {
                mainMenu();
            } catch (FileNotFoundException e) {
                System.out.println("The file could not be found");
                e.printStackTrace();
            }
        }
    }

    // User selects a restaurant by name with some input that might be found in the restaurant
    // name.
    public static void searchByRest() throws IOException{
        Restaurants r = new Restaurants();
        
        java.util.List<String> restNames = List.copyOf(r.getRestNames());

        String option;
        String input;
        int selection = 0;
        int listSize; 
        PrintStream out = System.out;
        String lines = "-".repeat(54);

        out.print("Please enter a restaurant name: ");
        option = sc.nextLine();

        out.println(lines);
        out.println("> Select from matching list");
        out.println(lines);

        ArrayList<String> restNamesPositions = new ArrayList<>();

        // Searches througha list of restaurant names for a matching name.
        AtomicInteger i = new AtomicInteger(1);
        Pattern pattern = Pattern.compile(option,Pattern.CASE_INSENSITIVE);
        for(String names : restNames){
            if(pattern.matcher(names).find()){
                out.println("   " + i.getAndIncrement() + ") " + names);
                restNamesPositions.add(names);
            }
        }
        out.println("   " + i.get() + ") Go to main menu");
        
        out.print("Please select: ");
        listSize = restNamesPositions.size();
        input = sc.nextLine();
            try {
                selection = Integer.valueOf(input);
            } catch (NumberFormatException e) {
                while (selection < 1 && selection > i.get()){
                    System.out.println("Error, please enter a number between 1 and " + i.get());
                    System.out.println();
                }
                System.out.println("Error, please enter a number between 1 and " + i.get());
                System.out.println();
            }
        selection = selection - 1;
        
        if (selection < listSize){
            try {
                restMenus(restNamesPositions.get(selection));
            } catch (FileNotFoundException e) {
                System.out.println("The file could not be found");
                e.printStackTrace();
            }
        }
        else if (selection == listSize){
            try {
                mainMenu();
            } catch (FileNotFoundException e) {
                System.out.println("The file could not be found");
                e.printStackTrace();
            }
        }
    }
    
    // Receives selection from searchByRest(), and finds the restaurant that contains that
    // word. Prints a list of the selected restaurants and receives order details.
    public static void restMenus(String selectedRestaurant) throws IOException  {
        
        Restaurants r = new Restaurants();
        Orders o = new Orders(selectedRestaurant);
        
        java.util.List<ArrayList<String>> restList = List.copyOf(r.getRestaurantL());
        
        PrintStream out = System.out;
        String lines = "-".repeat(54);
        String input;
        String inputAmount;
        int selection = 0;
        int amount = 0;
        int listSize;
        Double itemPrice = 0.00;
        String product = "";
        boolean exit = true;

        // Searches through an ArrayList of resturant names, and selects the menu from
        // the one that corresponds with the search.
        ArrayList<String> restaurant = new ArrayList<>();
        HashMap<String,Double> menuPricesMap = new HashMap<>();
        for (int i = 0; i < restList.size(); i++){
            if (restList.get(i).get(0).matches(selectedRestaurant)){
                restaurant.addAll(restList.get(i));
            }
        }
        List<String> productList = new ArrayList<>();

        // Puts the product name in a list and the products and prices in a HashMap.
        for (int i = 2; i < restaurant.size(); i++){
            String menu = restaurant.get(i).replaceAll("[-$].*","");
            Double prices = Double.parseDouble(restaurant.get(i).replaceAll("^.*[-$]",""));
            menuPricesMap.put(menu,prices);
            productList.add(menu);
        }
        
        listSize = productList.size();
        do {
        out.println(lines);
        out.println("> Select a food item from " + selectedRestaurant);
        out.println(lines);

        Iterator<Entry<String, Double> > newIterator = menuPricesMap.entrySet().iterator();

        // Produces a menu of the restaurant with prices.
        int i = 1;
        while (newIterator.hasNext()) {
            Entry<String, Double> iterMap = newIterator.next();

                out.printf("   %-1d) %-33s$%4.2f%n", i, iterMap.getKey(), iterMap.getValue());
                productList.add(iterMap.getKey());
                i++;
            }
        out.println("   " + i + ") No more");

        out.print("Please select: ");
        
        input = sc.nextLine();
            try {
                selection = Integer.valueOf(input);
            } catch (NumberFormatException e) {
                while (selection < 1 && selection > i) {
                    System.out.println("Error, please enter a number between 1 and " + i);
                    System.out.println();
                }
                System.out.println("Error, please enter a number between 1 and " + i);
                System.out.println();
            }
        selection = selection - 1;    
        
        out.print("Please enter amount: ");
        //amount = Integer.parseInt(sc.nextLine());
        inputAmount = sc.nextLine();
            try {
                amount = Integer.valueOf(input);
            } catch (NumberFormatException e) {
                while (amount < 0) {
                    System.out.println("Error, please enter 0 or more");
                    System.out.println();
                }
                System.out.println("Error, please enter 0 or more");
                System.out.println();
            }

        itemPrice = menuPricesMap.get(productList.get(selection));
        product = productList.get(selection);

        //new Orders(amount, itemPrice, product, exit);
        o.setPrice(itemPrice);    
        o.setProduct(product);
        o.setAmount(amount);
        
        if (selection == listSize){
            //exit = true;
            o.setExit(!exit);
            try {
                passingAList(selectedRestaurant);
                mainMenu();
            } catch (FileNotFoundException e) {
                System.out.println("The file could not be found");
                e.printStackTrace();
            }
            //new Orders(amount, itemPrice, product, exit);
        }
        
        } while (selection != listSize);
        
    }

    // Receives the processed information from the orders from each restaurant. It stores it
    // in the List of ArrayLists in this class.
    public static void passingAList(String selectedRestaurant) throws IOException{

        Orders o = new Orders(selectedRestaurant);
        List<String> eachOrder = new ArrayList<>();
        eachOrder = List.copyOf(o.getTotalPerProdList());
        Billing2 b = new Billing2(selectedRestaurant);
        List <Billing2> eachBill = new ArrayList<>();
        double deliveryFee = b.getDeliveryFee();
        double totalProducts = b.getTotalProducts();
        double discount = b.getDiscount();
        double discountDelivFee = b.getDiscountDelivFee();
        try {
            eachBill.add(new Billing2(selectedRestaurant, deliveryFee, totalProducts, discount, discountDelivFee));
        } catch (FileNotFoundException e) {
            System.out.println("The file could not be found");
            e.printStackTrace();
        }
        try {
        finalBill.add(eachBill);
        totalPerProdL.add(eachOrder);
        } catch (NullPointerException n) {
            System.out.println("The order could not be found");
            n.printStackTrace();
            try {
                mainMenu();
            } catch (FileNotFoundException e) {
                System.out.println("The file could not be found");
                e.printStackTrace();
            }
        }
    }

    // Transforms object of origin Billing to double in order to process account.
    public static double objectToDouble(Object obj) {
        String str = obj.toString();
        return Double.valueOf(str);
    }

    // Processes the orders and prints the final bill and billing details.
    public static void checkout(){
        PrintStream out = System.out;

        //selectedRestaurant, deliveryFee, totalProducts, discount, discountDelivFee
        double orderPrice = 0.00; 
        double deliveryFee = 0.00; 
        double savings = 0.00;
        double totalFinal = 0.00; 
        double totalOrder = 0.00; 
        double totalDelFee = 0.00; 
        double totalDiscounts = 0.00; 
        double totalDiscDFee = 0.00;

        String lines = "-".repeat(54);
        out.println(lines);
        out.println("You have ordered the following items");
        out.println(lines);

        for (int i = 0; i < finalBill.size(); i++){
            String name = finalBill.get(i).get(0).toString();
            out.println(name);
            
            
            for (int j = 0; j < totalPerProdL.size(); j++){
                int g = 1;
                while ( g < totalPerProdL.get(j).size()){
                    out.printf(" %s %-25s$%5sn", totalPerProdL.get(j).get(g), totalPerProdL.get(j).get(g + 1), totalPerProdL.get(j).get(g + 2));
                    g = g + 3;
                    System.out.println(totalPerProdL);
                }
            }
            try{
                Double eachOrderDelFee = objectToDouble(finalBill.get(i).get(1));
            out.printf("Delivery fee%-25fn", eachOrderDelFee);
            } catch (IndexOutOfBoundsException index){
                System.out.println("Your order is empty");
                index.printStackTrace();
            }
            

            totalDelFee += objectToDouble(finalBill.get(i).get(1));
            totalOrder += objectToDouble(finalBill.get(i).get(2));
            totalDiscounts += objectToDouble(finalBill.get(i).get(3));
            totalDiscDFee +=  objectToDouble(finalBill.get(i).get(4));    
        }

        orderPrice = totalOrder - totalDiscounts; 
        deliveryFee = totalDelFee - totalDiscDFee; 
        savings = totalDiscounts + totalDiscDFee;
        totalFinal = orderPrice + deliveryFee;

        out.println(lines);
        out.printf("%-20s$%18.2f%n", "Order price:", orderPrice);
        out.printf("%-20s$%18.2f%n", "Delivery Fee:", deliveryFee);
        out.printf("%-20s$%18.2f%n", "You have saved:", savings);
        out.printf("%-20s$%18.2f%n", "Total amount to pay:", totalFinal);
        out.println(lines);
        out.println("Thanks for ordering with Melbourne Eats. Enjoy your meal.");
    }

    public static void main(String[] args) throws IOException{
        System.out.println();
        System.out.println("Welcome to Melbourne Eats");
        mainMenu();
    }

}

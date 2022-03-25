import java.io.IOException;
import java.io.PrintStream;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class DriverClass2 {
    private static Scanner sc = new Scanner(System.in);
    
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
                    out.println("In option 3");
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
            option = "Fast food";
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
        int position;
        
        AtomicInteger i = new AtomicInteger(1);
        List<String> namesPositions = new ArrayList<>();
        catMap.forEach ((key, value) -> {
            if (Objects.equals(value, option)){
                System.out.println("   " + i.getAndIncrement() + ") " + key);
                namesPositions.add(key);
            }
        });
        System.out.println("   " + i.get() + ") Go To main menu");

        System.out.println("Please select: ");
        position = Integer.parseInt(sc.nextLine());
        
        menus(namesPositions.get(position - 1));
        //return selection;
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

        ArrayList<String> namesPositions = new ArrayList<>();
        AtomicInteger i = new AtomicInteger(1);
        //Pattern pattern = Pattern.compile(option,Pattern.CASE_INSENSITIVE);
        for(String names : restNames){
            if (names.contains(option)){
            //if(pattern.matcher(names).find()){
                out.println("   " + i.getAndIncrement() + ")" + names);
                namesPositions.add(names);
            }
        }
        out.println("   " + i.get() + ") Go to main menu");
        out.println("Please select: ");
        selection = Integer.parseInt(sc.nextLine());
        menus(namesPositions.get(selection));
        //return selection;
        
    }
    
    public static void menus(String selection) throws IOException {
        
        Restaurants2 r = new Restaurants2();
        java.util.List<ArrayList<String>> restList = List.copyOf(r.getRestaurantL());

        ArrayList<String> selectedRestaurant = new ArrayList<>();
        for (int i = 0; i < restList.size(); i++){
            if (restList.get(i).get(0).matches(selection)){
                selectedRestaurant.addAll(restList.get(i));

            }
        }

        
        /*for (String restaurant : restList){
            if (restList.contains(selection)){
            if (restaurant.matches(selection)){
                selectedRestaurant.addAll(restaurant);
            }
        }*/

    }
    public static void main(String[] args) throws IOException{
        System.out.println();
        System.out.println("Welcome to Melbourne Eats");
        mainMenu();
        
    }
}

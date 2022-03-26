import java.util.*;

public class Tryouts {
    public static void main(String[] args){
        ArrayList<String> namesPositions = new ArrayList<>();
        namesPositions.add("Burger King");
        namesPositions.add(" Fast food");
        namesPositions.add("Funky Burger-$12.00");
        namesPositions.add("French Fries-$7.50");
        namesPositions.add("Coca Cola-$2.00");

        // rejex to remove double space: ("\\s+", " ")
        // yourString = yourString.replaceAll("\\s+", " ");

        //This one works!!
        ArrayList <String> namesPositions2 = new ArrayList<>();
        for (int i = 0; i < namesPositions.size(); i++){
            String names = namesPositions.get(i).replaceAll("\\s+", "");
            namesPositions2.add(names);
        }
        /*for (String names : namesPositions){
            String names2 = names.replaceAll("", " ");
            namesPositions2.add(names);

        }*/

        //String names = namesPositions.get(1).replaceAll("\\s+", " ");
        //System.out.println(names);
        HashMap<String,Double> menuPricesMap = new HashMap<>();
        for (int i = 2; i < namesPositions.size(); i++){
            String menu = namesPositions.get(i).replaceAll("[-$].*","");
            String prices = namesPositions.get(i).replaceAll("^.*[-$]","");
            menuPricesMap.put(menu, Double.parseDouble(prices));
            //menuPricesMap.put(menu, prices);
        }

        //System.out.println("First ArrayList: "+ namesPositions);
        //System.out.println("Second ArrayList: "+ namesPositions2);
        //System.out.println("Menu HashMap: "+ menuPricesMap);
        //Doesn't work
        //namesPositions2 = ((ArrayList)namesPositions.clone()).replaceAll("\\s+", " ");
        //namesPositions2 = namesPositions.replaceAll("\\s+", " ");

        //List<String> txtArray = new ArrayList<>();
       // List<String> discounts = new ArrayList<>();

        String txtArray = "[0,10),0%, [10,20),10%, [20,300,15%, [30,0,20%, 2,50%";
        //for (int j = 0; j < txtArray.size(); j++ ){
            //String cleanedNum = txtArray.get(j).replaceAll("\\s+", "");
            String cleanedNum = txtArray.replaceAll("\\s+", "");
            String cleanedNum1 = cleanedNum.replaceAll("[^0-9,$]", "");
            //String cleanedNum2 = cleanedNum1.replaceAll(",","-");
            //discounts.add(cleanedNum1);
            String [] array = cleanedNum1.split(",");
            array[7] = "30";
            ArrayList<String> discounts = new ArrayList<>(Arrays.asList(array));
            String disc1 = discounts.get((discounts.size())-2);
            String disc2 = discounts.get((discounts.size())-1);
            discounts.add(disc1 + "," + disc2);
        //}


        System.out.println(discounts);
        //for (int j = 0; j < array.length; j++ ){
        //    System.out.println(array[j]);
        }
    
    
}
/*
[[Burger King, Fast food, Funky Burger-$12.00, French Fries-$7.50, Coca Cola-$2.00], 
[Chicken King, Fast food, Chicken Wings-$4.50, Chicken Burger-$11.00, Orange Juice-$3.00, Tomato Juice-$3.50], 
[Holly Cow, Fast food, Big Cheese Burger-$14.00, Satay Beef Burger-$13.00, Ice Tea-$3.00], 
[Moeders R., Restaurant, Lobster Soup-$25.00, Fish of the Day-$22.00, Mommy's Apple Pie-$8.00, Irish Coffee-$4.50], 
[Just Salads R., Restaurant,  Caesar Salad-$11.00, Veggie Paradise-$12.00, Chick Peas Wrap-$10.00, Coconut Water-$2.50],
[Tea House, Cafe, Tiramisu-$8.00, Chocolate Mousse-$7.50, Bubble Tea-$4.50, Green Tea-$3.50], 
[Kedai Satay,  Restaurant,  Grilled Beef Ribs-$12.50,  Satay Chicken-$11.50,  Orange Juice-$3.50],
[Meetbowl, Restaurant, Batagor Bandung-$12.00, Smashed Chicken-$14.00, Iced Lemon Tea-$3.00, Teh Kotak-$3.00], 
[Warung Coffee, Cafe, Indomie Toastie-$8.00,  Beef Yellow Rice-$11.00,  Latte-$4.20,  Magic-$4.00], 
[Salero Kito, Fast food, Ayam Pop on Rice-$14.00, Ox Tail on Rice-$15.00, Teh Botol-$3.00], 
[Kata Kita, Restaurant, Slow-cooked Madura duck-$20.00, Javanese Fried Rice-$15.00, Rolled Balinese Chicken-$14.00, Iced Coffee-$5.50], 
[Pondok Nasi Bakar Melbourne, Fast food, Beef Rendang-$12.90, Grilled Fish-$15.00, Smashed Grilled Beef Ribs-$15.00, Iced Lemon Tea-$3.50]]
{Kedai Satay= Restaurant, Meetbowl=Restaurant, Salero Kito=Fast food, Kata Kita=Restaurant, Moeders R.=Restaurant, Pondok Nasi Bakar Melbourne=Fast food, Holly Cow=Fast food, Tea House=Cafe, Chicken King=Fast food, Warung Coffee=Cafe, Burger King=Fast food, Just Salads R.=Restaurant}

*/
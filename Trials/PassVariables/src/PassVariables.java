public class PassVariables {
    public static void main(String[] args) {
        int argInt = 99;
        Box argBox = new Box();
        argBox.length = 5;
        argBox.height = 5;
        argBox.width = 5;

        System.out.println("\nOriginal values from main method...");
        System.out.println("argInt = " + argInt);
        System.out.println("argBox dimensions: "  + argBox.length + ", " + argBox.height + ", " + argBox.width);
        System.out.println("argBox = " + argBox);
        System.out.println();

        Acme proof = new Acme();
        proof.passbyValue(41, argInt, argBox);

        System.out.println("\n------------\nValues back in main method...");
        System.out.println("argInt = " + argInt);
        System.out.println("argBox dimensions: " + argBox.length + ", " + argBox.height + ", " + argBox.width);
        System.out.println("argBox = " + argBox);
        System.out.println();
    }
    /**Some people will say incorrectly that objects are passed "by reference".
     * In programming language design, the term pass by reference properly means
     * that when an argument is passed to a function, the invoked function gets 
     * a reference to the original value, not a copy of it's value. If the function
     * modifies its parameter, the value in the calling code will be changed beacuse
     * the argument and parameter use the same slot in memory. The java programming
     * language does not pass objects by reference; it passes object reference by value.
     * Because two copies of the same reference refer to the same actual object,
     * changes made through one reference variable are visible through the other.
     * There is exactly one parameter passing mode-pass by value- and that keep things simple.
     */
}

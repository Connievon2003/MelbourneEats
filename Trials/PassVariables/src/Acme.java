public class Acme {
    void passbyValue(int paramLiteral, int paramInt, Box paramBox){
        System.out.println("\n----------\nInvoking passByValue...");

        paramLiteral++; //it was a literal as an argument - nothing to prove!
        System.out.println("Nothing to prove, paramLiteral = " + paramLiteral);

        paramInt++;
        System.out.println("paramInt = " + paramInt);

        //Box anotherBox = new Box;
        //paramBox = anotherBox

        paramBox.length = 14;
        paramBox.height = 14;
        paramBox.width = 14;
        System.out.println("paramBox dimensions: " + paramBox.length + ", " + paramBox.height + ", " + paramBox.width);
        System.out.println("paramBox = " + paramBox);
    }
}

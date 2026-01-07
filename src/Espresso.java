import com.sun.jdi.InvalidTypeException;

public class Espresso extends Coffee {

    int numberOfShots;

      public Espresso(String name, String roast, double price, int numberOfShots) throws ArithmeticException {
        super(name, roast, price);

                this.numberOfShots = numberOfShots;
        if (numberOfShots <= 0) {
            throw new ArithmeticException("please select at least 1 serving!");
        }
    }

    public void printEspressoDetails() {
        System.out.println("You asked for " + numberOfShots + " servings!");
        System.out.println("Every serving of Espresso costs " + price + "$. Your total bill is " + (price * numberOfShots) + "$.");
    }
}

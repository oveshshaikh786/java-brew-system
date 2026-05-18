import java.util.Scanner;

public class CoffeeMachine {

    public static void main(String[] args) {

        // Create a Scanner object to read input
        Scanner keyboard = new Scanner(System.in);

        while (true) {
            System.out.println("\nWelcome to the Coffee Machine!");
            System.out.println("Select an option to continue:");
            System.out.println("1. Espresso");
            System.out.println("2. Latte");
            System.out.println("3. Exit");
            System.out.print("Enter your choice (1, 2, or 3): ");

            // Read user's choice
            int choice = keyboard.nextInt();

            switch (choice) {
                case 1:
                    // Initialize the name and price of Espresso
                    String espressoName = "Espresso";
                    double espressoPrice = 2.50;

                    // Ask the user for the type of roast
                    System.out.print("What Roast would you like? (light, medium, dark): ");
                    String espressoRoast = keyboard.next();

                    // Ask the user for the number of servings
                    System.out.print("How many servings would you like? (a number please): ");
                    int numberOfShots = keyboard.nextInt();

                    // Retry until a valid number of servings is provided
                    Espresso myEspresso = null;
                    while (myEspresso == null) {
                        try {
                            myEspresso = new Espresso(espressoName, espressoRoast, espressoPrice, numberOfShots);
                        } catch (ArithmeticException e) {
                            System.out.println("Invalid servings: " + e.getMessage());
                            System.out.print("How many servings would you like? (a number please): ");
                            numberOfShots = keyboard.nextInt();
                        }
                    }

                    myEspresso.grindBeans();
                    myEspresso.brewCoffee();
                    myEspresso.printInfo();
                    myEspresso.printEspressoDetails();
                    break;
                case 2:
                    // Initialize the name and price of Latte
                    String latteName = "Latte";
                    double lattePrice = 3.50;

                    // Ask the user for the type of roast
                    System.out.print("What Roast would you like? (light, medium, dark): ");
                    String latteRoast = keyboard.next();

                    // Ask the user for the milk type
                    System.out.print("What milk type would you like? (whole, skim, almond, oat): ");
                    String milkType = keyboard.next();

                    // Ask the user if they want syrup
                    System.out.print("Would you like syrup? (yes/no): ");
                    String syrupWanted = keyboard.next();

                    String syrupFlavor = "no";
                    if (syrupWanted.equals("yes")) {
                        System.out.print("Which flavor would you like? (vanilla, caramel, hazelnut): ");
                        syrupFlavor = keyboard.next();
                    }

                    // Retry until a valid milk type is provided
                    Latte myLatte = null;
                    while (myLatte == null) {
                        try {
                            myLatte = new Latte(latteName, latteRoast, lattePrice, milkType, syrupFlavor);
                        } catch (IllegalArgumentException e) {
                            System.out.println("Invalid milk type: " + e.getMessage());
                            System.out.print("What milk type would you like? (whole, skim, almond, oat): ");
                            milkType = keyboard.next();
                        }
                    }

                    myLatte.grindBeans();
                    myLatte.brewCoffee();
                    myLatte.printInfo();
                    myLatte.printLatteDetails();
                    break;
                case 3:
                    System.out.println("Thank you for using the Coffee Machine!");
                    return;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }
    }
}

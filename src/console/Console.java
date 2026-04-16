package console;
import java.util.List;
import java.util.Scanner;




public class Console {
    final Scanner scanner;
    public Console (Scanner scanner) {
        this.scanner = scanner;
    }   
    public double collectNumber() {
        boolean valid = false;
        double number = Double.NaN;

        while (!valid) {
            try {
                System.out.print("Enter a number: ");
                number = this.scanner.nextDouble();
                scanner.nextLine();
                valid = true;
            } catch (Exception e) {
                System.out.println("Please enter a valid number");
                this.scanner.nextLine();
            }
        }
        return number;
    }
    public String collectOperation() {
        while (true) { 
            System.out.print("Enter Operation (add, sub, mul, div, sqrt, exp, abs, root, history): ");
            String op = scanner.nextLine();
            return op;
    }

    }
    public void printAnswer(double ans) {
        System.out.println("Your answer is: " + ans);
    }
    public void printOperationError(Exception e) {
        System.out.println("Error " + e.getMessage());
    }
    public String getRawInput() {
        return scanner.nextLine();
    }
   public boolean usePrevAns(double prevAns) {

    System.out.print("Use previous answer ("+ prevAns + ") (y/n): ");
    String choice = scanner.nextLine().trim().toLowerCase();

    return choice.equals("y");
   }
   public void printHistory(List<String> history) {
    if (history.isEmpty()) {
        System.out.println("No history yet.");
        return;
    }
    System.out.println("    Calculation History    ");

    for (int i = 0; i<history.size(); i++) {
        System.out.println((i + 1) + ". " + history.get(i));
    }
   }
   public String collectCommand(){
        while (true) { 
            System.out.print("Enter Command (calculate, history): ");
            String command = scanner.nextLine().trim().toLowerCase();
            return command;
   }
}
}

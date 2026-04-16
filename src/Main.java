import console.Console;
import control.Controller;
import java.util.Scanner;


class Main {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        Console console = new Console(scanner);
        Controller controller = new Controller(console);

        boolean running = true;

        while (running) {
            controller.executeCalculation();

            System.out.print("Continue? (y/n)");
            String input = scanner.nextLine().trim().toLowerCase();

            if (!input.equals("y")) {
                running = false;
            }
        }

    scanner.close();

    }

}
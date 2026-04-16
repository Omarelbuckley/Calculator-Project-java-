package control;
import command.Commands;
import console.Console;
import exceptions.InvalidOperationException;
import java.util.ArrayList;
import java.util.List;
import operations.Operation;
import operations.OperationSelector;


public class Controller {
    Console console;
    private Double prevAns = null;
    private final List<String> history = new ArrayList<>();

    public Controller(Console console){
        this.console = console;
    }

    public void executeCalculation() {


        String comm = console.collectCommand().trim().toUpperCase();
        Commands command;


        try{command = Commands.valueOf(comm);
        } catch (Exception e) { 
            command = Commands.CALCULATE;
        }
        if (command == Commands.HISTORY) {
            console.printHistory(history);
            return;

        }


        String op = console.collectOperation().trim().toLowerCase();
        Operation operation = OperationSelector.select(op);
        int count = operation.getInputCount();

        double[] inputs = new double[count];
        for (int i = 0; i < count; i++){

            if (i== 0 && prevAns != null && console.usePrevAns(prevAns)) {
                    inputs [i] = prevAns;
                    continue;     
            }
            inputs[i] = console.collectNumber();
        }
  

        try {
            double ans = operation.apply(inputs);
            console.printAnswer(ans);
            prevAns = ans;
            history.add(formatHistory(op, inputs, ans));

        } catch (InvalidOperationException e) {
            this.console.printOperationError(e);

        }

    }

    private String formatHistory(String op, double[] inputs, double result) {
        StringBuilder sb = new StringBuilder();

        sb.append(op).append(" ");

        for (double d : inputs) {
            sb.append(d).append(" ");
        }
        sb.append("= "). append(result);
        return sb.toString();
    }
}

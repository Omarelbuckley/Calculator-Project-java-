package operations;
import java.util.HashMap;
import java.util.Map;



public class OperationSelector {
        private static final Map<String, Operation> operations = new HashMap<>();
            static 
            {operations.put("add", new AddOperation());
            operations.put("sub", new SubtractOperation());
            operations.put("mul", new MultiplyOperation());
            operations.put("div", new DivideOperation());
            operations.put("sqrt", new SqrtOperation());
            operations.put("exp", new ExpOperation());
            operations.put("abs", new AbsOperation());
            operations.put("root", new NthRootOperation());}

        public static Operation select(String op) {

            Operation operation = operations.get(op);

            if (operation == null) {
                throw new IllegalArgumentException("Invalid Operation: " + op);
            }       
            return operation;
            }
        public static boolean isValid(String op) {
            return operations.containsKey(op);
        }
            
            

}


package operations;

import exceptions.InvalidOperationException;

public class NthRootOperation implements Operation{
    @Override
    public int getInputCount(){
        return 2;
    }
    @Override public double apply(double[] inputs) throws InvalidOperationException {
        if(inputs[1] == 0) {
            throw new InvalidOperationException("Cannot take 0th Power");
        }
        if(inputs[1]%2 == 0 && inputs[0] < 0) {
            throw new InvalidOperationException("Cannot take even root of a negative.");
        }
        return Math.pow(inputs[0], 1/inputs[1]);
    }

    
}

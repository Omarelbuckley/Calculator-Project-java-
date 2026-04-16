package operations;

import exceptions.InvalidOperationException;

public class SubtractOperation implements Operation{
    @Override
    public int getInputCount(){
        return 2;
    }
    @Override public double apply(double[] inputs) throws InvalidOperationException {
        return inputs[0] - inputs[1];
    }
    
}

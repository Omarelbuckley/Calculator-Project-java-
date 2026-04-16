package operations;

import exceptions.InvalidOperationException;

public class AbsOperation implements Operation{
    @Override
    public int getInputCount(){
        return 1;
    }
    @Override public double apply(double[] inputs) throws InvalidOperationException {
        return Math.abs(inputs[0]);
    }
    
}

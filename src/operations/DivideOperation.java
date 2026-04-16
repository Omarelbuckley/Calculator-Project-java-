package operations;

import exceptions.InvalidOperationException;


public class DivideOperation implements Operation{
    @Override
    public int getInputCount(){
        return 2;
    }
    @Override public double apply(double[] inputs) throws InvalidOperationException {
        if(inputs[1] == 0) {
            throw new InvalidOperationException("Cannot Divide by 0");
        }
        
        return inputs[0] / inputs[1];
    }
}

package operations;

import exceptions.InvalidOperationException;

public class ExpOperation implements Operation{
    @Override
    public int getInputCount(){
        return 2;
    }
    @Override public double apply(double[] inputs) throws InvalidOperationException{
        return  Math.pow(inputs[0], inputs[1]);
    }

}

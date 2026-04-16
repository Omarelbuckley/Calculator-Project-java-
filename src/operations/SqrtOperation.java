package operations;

import exceptions.InvalidOperationException;


public class SqrtOperation implements Operation{
    @Override
    public int getInputCount() {
        return 1;
    }
    @Override public double apply(double[] inputs) throws InvalidOperationException {
        if (inputs[0] < 0) {
            throw new InvalidOperationException("Cannot sqare root a negative");
        }
        return Math.pow(inputs[0], 0.5);
    }
}


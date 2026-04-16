
package operations;

import exceptions.InvalidOperationException;


public interface Operation {
        int getInputCount();

        double apply(double[] inputs) throws InvalidOperationException;
    }


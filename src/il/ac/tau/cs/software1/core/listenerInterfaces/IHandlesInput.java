package il.ac.tau.cs.software1.core.listenerInterfaces;

import il.ac.tau.cs.software1.core.EInputType;
import il.ac.tau.cs.software1.core.IPacmanGameState;

public interface IHandlesInput {
    void onInput(EInputType input, IPacmanGameState state);
}

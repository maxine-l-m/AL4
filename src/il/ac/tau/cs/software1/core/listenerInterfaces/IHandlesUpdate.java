package il.ac.tau.cs.software1.core.listenerInterfaces;

import il.ac.tau.cs.software1.core.IPacmanGameState;

public interface IHandlesUpdate {
    void onUpdate(IPacmanGameState state);
}

package il.ac.tau.cs.software1.core;

import java.util.List;

import il.ac.tau.cs.software1.gameObjects.PacmanGameObject;

public interface IPacmanGameState {
    List<PacmanGameObject> getGameObjects();
    void spawnObject(PacmanGameObject object);
}

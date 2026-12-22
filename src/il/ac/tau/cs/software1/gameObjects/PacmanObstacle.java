package il.ac.tau.cs.software1.gameObjects;

import il.ac.tau.cs.software1.components.*;
import il.ac.tau.cs.software1.constants.TextureName;
import il.ac.tau.cs.software1.pacman.GridPosition;

public class PacmanObstacle extends PacmanGameObject {

	public PacmanObstacle(GridPosition initialPosition) {
		super(initialPosition, new ImageComponent(TextureName.wall));
	}

}

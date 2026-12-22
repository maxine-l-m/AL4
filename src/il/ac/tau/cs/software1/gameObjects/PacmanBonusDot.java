package il.ac.tau.cs.software1.gameObjects;

import il.ac.tau.cs.software1.components.*;
import il.ac.tau.cs.software1.constants.TextureName;
import il.ac.tau.cs.software1.pacman.GridPosition;

public class PacmanBonusDot extends PacmanBonus {

	public PacmanBonusDot(GridPosition initialPosition) {
		super(initialPosition, new ImageComponent(TextureName.bonusDot), 10);
	}
}

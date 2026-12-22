package il.ac.tau.cs.software1.pacman;

import il.ac.tau.cs.software1.components.*;
import il.ac.tau.cs.software1.constants.TextureName;

public class PacmanBonusDot extends PacmanBonus {

	public PacmanBonusDot(GridPosition initialPosition) {
		super(initialPosition, new ImageComponent(TextureName.bonusDot), 10);
	}
}

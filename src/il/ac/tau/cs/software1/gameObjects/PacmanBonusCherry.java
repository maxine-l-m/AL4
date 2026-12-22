package il.ac.tau.cs.software1.gameObjects;

import il.ac.tau.cs.software1.components.ImageComponent;
import il.ac.tau.cs.software1.constants.TextureName;
import il.ac.tau.cs.software1.pacman.GridPosition;

// Please Note: not sure if you wanna keep this in
public class PacmanBonusCherry extends PacmanBonus {

    public PacmanBonusCherry(GridPosition initialPosition) {
        super(initialPosition, new ImageComponent(TextureName.bonusCherry), 30);
    }
}

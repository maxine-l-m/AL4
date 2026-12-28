package il.ac.tau.cs.software1.gameObjects;

import il.ac.tau.cs.software1.core.*;
import il.ac.tau.cs.software1.core.listenerInterfaces.*;

import java.util.Map;

import il.ac.tau.cs.software1.components.ImageComponent;
import il.ac.tau.cs.software1.constants.SizesConstants;
import il.ac.tau.cs.software1.constants.TextureName;
import il.ac.tau.cs.software1.math.Vector2;
import il.ac.tau.cs.software1.pacman.GridPosition;

public class PacmanPlayer extends PacmanGameObject implements IHandlesInput, IHandlesUpdate {

	protected int score = 0;

	public PacmanPlayer(GridPosition initialPosition) {
		super(initialPosition, new ImageComponent(TextureName.player));
		// transformComponent.scale.multiply(2.f);
	}

	private Vector2 requestedVelocity;

	private static Map<EInputType, Vector2> inputToVelocity = Map.ofEntries(
			Map.entry(EInputType.INPUT_RIGHT, new Vector2(1, 0)),
			Map.entry(EInputType.INPUT_LEFT, new Vector2(-1, 0)),
			Map.entry(EInputType.INPUT_UP, new Vector2(0, 1)),
			Map.entry(EInputType.INPUT_DOWN, new Vector2(0, -1)));

	@Override
	public void onInput(EInputType input, IPacmanGameState state) {
		// Handle player input
		Vector2 velocity = PacmanPlayer.inputToVelocity.get(input);
		if (velocity != null) {
			this.requestedVelocity = velocity;
		}
	}

	private void updateVelocity(IPacmanGameState state) {
		Vector2 adjustedRequestedVelocity = new Vector2(
				requestedVelocity.x * SizesConstants.cellWidth,
				requestedVelocity.y * SizesConstants.cellHeight);

		if (CollisionDetection.canPerformTick(
				this,
				state.getGameObjects(),
				adjustedRequestedVelocity,
				(obj) -> obj instanceof PacmanObstacle)) {
			velocityComponent.velocity = requestedVelocity;
			requestedVelocity = null;
		}

	}

	@Override
	public void onUpdate(IPacmanGameState state) {

		if (requestedVelocity != null) {
			this.updateVelocity(state);
		}

		this.updateGridPosition();
	}

	private void updateGridPosition() {
		this.gridPosition = this.gridPosition
				.Add(velocityComponent.velocity)
				.Clamp(SizesConstants.gridWidth, SizesConstants.gridHeight);
		this.snapTransformToGrid();
	}

	@Override
	public void onHit(GameObject other) {
		// No matter what, stop moving in a penetrating direction
		// After making a step and entering into collision, return one step back - and
		// stop moving
		if (other instanceof PacmanObstacle) {
			velocityComponent.velocity.x *= -1.f;
			velocityComponent.velocity.y *= -1.f;
			this.updateGridPosition();
			velocityComponent.velocity = new Vector2();
		}

		else if (other instanceof PacmanBonus) {
			PacmanBonus bonus = (PacmanBonus) other;
			addScore(bonus.getBonusScore());

			other.destroy();

		}
	}

	public void addScore(int bonus) {
		score += bonus;
		System.out.println("Score: " + String.valueOf(score));
	}

	public int getScore() {
		return score;
	}
}

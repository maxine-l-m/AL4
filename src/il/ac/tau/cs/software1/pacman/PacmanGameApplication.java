package il.ac.tau.cs.software1.pacman;

import java.util.*;

import il.ac.tau.cs.software1.constants.SizesConstants;
import il.ac.tau.cs.software1.constants.TextureName;
import il.ac.tau.cs.software1.core.*;
import il.ac.tau.cs.software1.core.listenerInterfaces.*;
import il.ac.tau.cs.software1.framework.*;
import il.ac.tau.cs.software1.gameObjects.*;
import il.ac.tau.cs.software1.math.*;

public final class PacmanGameApplication implements IGameLogic, IPacmanGameState {
	private boolean shouldQuit = false;

	private final int updateFrame = 5;
	private int currFrame = 0;

	private List<PacmanGameObject> objects;

	private ListenerCollection<?>[] allListenerCollections;

	private ListenerCollection<IHandlesInput> inputHandlers;
	private ListenerCollection<IHandlesUpdate> updateHandlers;

	public void init() {
		this.loadTextures();
		// Read scene
		this.objects = PacmanSceneReader.readScene("resources/scenes/second.txt");
		this.inputHandlers = new ListenerCollection<>(IHandlesInput.class, this.objects);
		this.updateHandlers = new ListenerCollection<>(IHandlesUpdate.class, this.objects);

		this.allListenerCollections = new ListenerCollection<?>[] { this.inputHandlers, this.updateHandlers };

	}

	private void loadTextures() {
		// Load texture assets
		Renderer.getInstance().addTexture(TextureName.cat, "resources/textures/Cat03.jpg");
		Renderer.getInstance().addTexture(TextureName.player,
				"resources/textures/kenney_tiny-dungeon/Tiles/tile_0112.png");
		Renderer.getInstance().addTexture(TextureName.wall,
				"resources/textures/kenney_tiny-dungeon/Tiles/tile_0040.png");
		Renderer.getInstance().addTexture(TextureName.bonusDot,
				"resources/textures/kenney_tiny-dungeon/Tiles/tile_0101.png");
		Renderer.getInstance().addTexture(TextureName.bonusCherry,
				"resources/textures/kenney_tiny-dungeon/Tiles/tile_0115.png"); // IMAGE FOR CHERRY BONUS
	}

	public void handleInput(EInputType input) {
		if (input == EInputType.INPUT_QUIT)
			shouldQuit = true;
		for (IHandlesInput inputHandler : inputHandlers) {
			inputHandler.onInput(input, this);
		}
	}

	public void update() {
		// Update only once per X frames (instead of 30/60 FPS)
		currFrame++;
		if (currFrame != updateFrame)
			return;
		currFrame = 0;

		for (IHandlesUpdate updateHandler : updateHandlers) {
			updateHandler.onUpdate(this);
		}

		CollisionDetection.collide(objects);
		objects.removeIf(obj -> obj.getShouldDelete());
	}

	public void render() {
		Renderer.getInstance().fillColor(100, 149, 237); // Cornflower Blue
		// Renderer.getInstance().fillColor(50, 50, 50);

		for (PacmanGameObject obj : objects)
			obj.render();
	}

	public boolean wantsToQuit() {
		return shouldQuit;
	}

	// #region IPacmanGameState

	@Override
	public List<PacmanGameObject> getGameObjects() {
		return this.objects;
	}

	@Override
	public void spawnObject(PacmanGameObject object) {
		this.objects.add(object);
		for (var listenerCollection : this.allListenerCollections) {
			listenerCollection.add(object);
		}
	}

	// #endregion

	public static void main(String[] args) {
		PacmanGameApplication pacmanLogic = new PacmanGameApplication();
		GameApplication gameApplication = new GameApplication(pacmanLogic, SizesConstants.screenWidth,
				SizesConstants.screenHeight, "SW1: Pac-Man!");
		gameApplication.run();
	}
}

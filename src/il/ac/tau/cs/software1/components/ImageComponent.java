package il.ac.tau.cs.software1.components;

import il.ac.tau.cs.software1.constants.TextureName;
import il.ac.tau.cs.software1.math.*;

public class ImageComponent implements IComponent {
	public Vector4 colorOverlay = new Vector4(1.f, 1.f, 1.f, 1.f);
	public boolean hasImage = true;
	public TextureName imageName;
	
	public ImageComponent(TextureName imageName) {
		this.imageName = imageName;
	}
	
}

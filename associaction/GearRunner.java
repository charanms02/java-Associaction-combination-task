package associaction;

public class GearRunner {
	public static void main(String[] args) {
		Gears g = new Gears("bat");
		Cricket c = new Cricket("Crp", "charan", g);
		c.display();
	}

}

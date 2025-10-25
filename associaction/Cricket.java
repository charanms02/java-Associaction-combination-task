package associaction;

public class Cricket {
	private String location;
	private Player player;
	private Gears gears;

	public Cricket(String location, String name, Gears gears) {
		super();
		this.location = location;
		this.player = new Player("charan");
		this.gears = gears;
	}
	public void display() {
		System.out.println("Loaction:"+this.location);
		System.out.println("player:"+this.player.getName());
		System.out.println("gearsName"+this.gears.getName());
	}

}

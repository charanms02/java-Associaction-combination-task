package associaction;

public class IphoneRunner {
	public static void main(String[] args) {
		Heart i = new Heart("pumping");
		Human h = new Human("chara", "iphone12",i );
		h.display();
			
	}

}

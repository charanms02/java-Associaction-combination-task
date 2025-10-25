package associaction;

public class MovieRunner {
	public static void main(String[] args) {
		Director dd = new Director("Charan");
		Movie movie = new Movie("H20", "Fighting", dd);
		movie.display();
	}

}

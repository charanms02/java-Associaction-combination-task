package associaction;

public class Movie {
	private String name;
	private Scene scene;
	private Director director;
	
	
	
	public Movie(String name,String action, Director director) {
		this.name = name;
		this.scene = new Scene(action);
		this.director = director;
	}
	public void display() {
		System.out.println("MovieName: "+this.name);
		System.out.println("SceneName: "+this.scene.getAction());
		System.out.println("DirectorName "+this.director.getDname());
		
	}

}

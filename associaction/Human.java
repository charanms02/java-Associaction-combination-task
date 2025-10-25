package associaction;

public class Human {
	private String name;
	private Iphone iphone;
	private Heart heart;
	public Human(String name, String brandName, Heart heart) {
		super();
		this.name = name;
		this.iphone = new Iphone(brandName);
		this.heart = heart;
	}
	void display() {
		System.out.println("HumanNmae: "+name);
		System.out.println("IphoneBrandName:"+this.iphone.getBrandName());
		System.out.println("Heartwork:"+this.heart.getWork());
		
	}
	
	
	

}

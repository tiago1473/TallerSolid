package Models;

public class Triangle implements Shape {
	
	private final double width;
	private final double height;
	
	public Triangle(double width, double height) {
		this.width = width;
		this.height = height;
	}
	
	public double getArea() {
		return getWidth() * getHeight() / 2 ;
	}

	public double getWidth() {return width;}

	public double getHeight() {return height;}
	
}

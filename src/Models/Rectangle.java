package Models;

public class Rectangle implements Shape {
	
	private final double width; 
	private final double height; 
	 
	public Rectangle(double width, double height) { 
	        this.width = width; 
	        this.height = height; 
	    }
	
	public double getArea() { 
        return getWidth() * getHeight(); 
    }

	public double getWidth() {
		return this.width;
	}

	public double getHeight() {
		return this.height;
	} 
	 
} 


package Controllers;
import Models.Shape;

public class AreaCalculator {
	
	public double sum(Shape[] shapes) { //Array de tipo "Shape" que recibe cualquier figura (rectangulo, circulo...)
							            //y como todas las figuras implementan el shape, entonces no necesito de if
		double totalArea = 0; 
		
		for (Shape shape : shapes) { 
			totalArea += shape.getArea();
		} 
	    return totalArea; 
	} 

}

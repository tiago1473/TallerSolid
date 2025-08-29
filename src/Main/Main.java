package Main;
import javax.swing.JOptionPane;
import Controllers.AreaCalculator; //Probamos las implementaciones realizadas
import Models.Circle;
import Models.Rectangle;
import Models.Shape;
import Models.Triangle;

public class Main {
	
	public static AreaCalculator calculator = new AreaCalculator();

	public static void main(String[] args) {
		
		Shape[] shapes = {  //Creo el arreglo de Shapes
				new Rectangle(4,5),
				new Circle(2),
				new Triangle(1,5),
				new Rectangle(4,6)
		};
		
		double areaShapes = calculator.sum(shapes);
		JOptionPane.showMessageDialog(null, "La suma de las áreas de las figuras es: " + areaShapes);
		
	}
}

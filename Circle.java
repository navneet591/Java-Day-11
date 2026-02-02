public class Circle extends Shape 
{
	private int radius;
	public Circle(int radius) 
	{
		this.radius = radius;
	}
	public void calculateArea()
	{
		double area = Math.PI * radius * radius;
		System.out.println("Area of circle: "+area);
	}
}

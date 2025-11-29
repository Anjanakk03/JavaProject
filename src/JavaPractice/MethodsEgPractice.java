package JavaPractice;

class PracticeShapes
{
  public void shapeMethod()
  {
	  System.out.println("Area of different shapes");
  }
}
class Square extends PracticeShapes
{
	public void sArea(int l)
	{
		int A=l*l;
		System.out.println("Area of square is :" +A);
	}
}
public class MethodsEgPractice {

	public static void main(String[] args) 
	{
       Square s=new Square();
       s.sArea(10);
	}

}

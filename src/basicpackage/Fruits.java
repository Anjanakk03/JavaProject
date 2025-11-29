package basicpackage;

public class Fruits
 {
    String color; // instance variable
    int price;  // instance variable
    static String fruitStall="K K";
    
	public static void main(String[] args) 
	{
		Fruits mango=new Fruits();
		Fruits orange=new Fruits();
		Fruits grape=new Fruits();
		Fruits apple=new Fruits();
		Fruits banana=new Fruits();
		
		mango.color="yellow"; // we can give value directly in pri t statement ans also by calling object
		mango.price=100;
		System.out.println(mango.color);
		System.out.println(mango.price);
		System.out.println(orange.color="orange");
		System.out.println(orange.price=80);
		System.out.println(grape.color="black");
		System.out.println(grape.price=130);
		System.out.println(apple.color="red");
        System.out.println(apple.price=140);
 		System.out.println(banana.color="Green");
	    System.out.println(banana.price=60);
	}
	

}

package basicpackage;

 public class AnimalExample 
 {
  public static void main(String[] args)
  {
	  AnimalExample cat=new AnimalExample();
	  cat.sleep();
	  cat.eat();
	  cat.sound();
  } 
  
  public void sleep()
  {
	  System.out.println("Cat is sleeping" );
  }
  public void eat()
  {
	  System.out.println("Cat is eating");
  }
  public void sound()
  {
	  System.out.println("Cat is making a sound");
  }
 }

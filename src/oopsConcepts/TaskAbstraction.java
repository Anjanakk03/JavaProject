package oopsConcepts;

class Monkey
{
 public void jump()
 {
	 System.out.println("jumps");
 }
 public void bite()
 {
	 System.out.println("Bites");
 }
}
interface basicAnimal 
{
	public void eat();
	public void sleep();
}
class Human extends Monkey implements basicAnimal
{
	@Override
	public void eat() 
	{
		System.out.println("eats");
	}
	@Override
	public void sleep() {
		System.out.println("Sleep");
	}
	@Override
	public void jump() {
		// TODO Auto-generated method stub
		super.jump();
	}
	@Override
	public void bite() {
		// TODO Auto-generated method stub
		super.bite();
	}
}
public class TaskAbstraction
{
	public static void main(String[] args) 
	{
		Human h=new Human();
		h.bite();
		h.eat();
		h.jump();
		h.sleep();
	}
}

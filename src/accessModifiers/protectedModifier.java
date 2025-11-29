package accessModifiers;
class Parent
{
protected void show()
{
System.out.println("Protected method");	
}

}
class protectedModifier extends Parent{
	

	public static void main(String[] args) {
		protectedModifier ob=new protectedModifier();
		ob.show();

	}

}

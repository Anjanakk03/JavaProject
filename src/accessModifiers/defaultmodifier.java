package accessModifiers;
class A
{
void display()
{
System.out.println("Default access");	
}
}
class defaultmodifier {

	public static void main(String[] args) {
		A ob=new A();
	    ob.display();
	}

}

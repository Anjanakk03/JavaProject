package JavaPractice;

public class VowelCountPg {

	public static void main(String[] args) 
	{
	String s="anjana";
	 char c[]=s.toCharArray();
	int vCount=0;
	for(char temp:c)
	{
	 if(temp=='a'||temp=='e'||temp=='i'||temp=='o'||temp=='u')
	 {
		 vCount++;
	 }
	}
	System.out.println(vCount);
	}

}

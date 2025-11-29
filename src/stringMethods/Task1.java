package stringMethods;

public class Task1 {

	public static void main(String[] args) 
	{
		String s="Luminar Technolab";
		char[] c=s.toCharArray();
		int d=0;
        for(char v:c) 
        {
        if(v=='a'||v=='e'||v=='i'||v=='o'||v=='u') 
        {
        	d++;
        }     
        }
		System.out.println("vowel count for the word "+s+" is "+d);
		
	}

}

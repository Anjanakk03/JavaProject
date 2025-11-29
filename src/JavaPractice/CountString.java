package JavaPractice;

public class CountString {

	  public static void main(String [] args)
	   {
	     String s="Anjana";
	     int count=0;
	     int n=s.length();
	     for(int i=0;i<n;i++)
	      {
	         char c=s.charAt(i);
	         count++;
	      }  
	     System.out.println("Character count is : "+count);
	   }
	}


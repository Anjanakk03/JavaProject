package JavaPractice;

public class PalindromPg {

	public static void main(String[] args) 
	{
       String s="himalayam";
       String  rev="";
       int l=s.length();
       for(int i=l-1;i>=0;i--)
       {
    	   rev=rev+s.charAt(i);
       }
       System.out.println(rev);
       if(s.equals(rev))
       {
      System.out.println("Palindrome" );
	}
       else
       {
    	   System.out.println("not a palindrome");
       }
	}
}

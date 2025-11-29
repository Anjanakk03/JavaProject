package stringMethods;

public class StringMethodsPg {

	public static void main(String[] args)
	{
	    String s="Hai Hello ";
	    String s3="hai hello";
	    String s1="hello";
	    String s2="Hai";
	    //1 equals()
	    System.out.println("equals() Method");
        System.out.println(s.equals(s1));
        System.out.println(s.equalsIgnoreCase(s3));
        System.out.println();
        
        // 2 concat()
        System.out.println("concat() Method");
        System.out.println(s1.concat(s2));
        System.out.println(2+4+s+4+5);
        System.out.println();
        
        //3 contains()
        System.out.println("contains() Method");
        System.out.println(s.contains(s2));
        System.out.println();
        
        //4 StartsWith() & EndsWith()
        System.out.println("StartsWith() & EndsWith() Method");
        System.out.println(s.startsWith("Hai"));
        System.out.println(s.endsWith("Hellow"));
        System.out.println();
        
        //5 toUppercase() & toLowercase()
        System.out.println("toUppercase() & toLowercase() methods");
        System.out.println(s.toLowerCase());
        System.out.println(s.toUpperCase());
        System.out.println();
        
        //7 charAt()
        System.out.println("charAt() Method");
        System.out.println(s.charAt(2));
        System.out.println();
        
        //8 trim()
        System.out.println("trim() method");
        String s4="     hello";
        System.out.println(s4);
        System.out.println(s4.trim());        
        System.out.println();
        
        //9 length()
        System.out.println("length() Method");
        System.out.println(s.length());
        System.out.println();
        
        //10 replace()
        System.out.println("repalce() method");
        System.out.println(s1.replace("hello", "Hii"));
        System.out.println();
        
        //11 for split the string to sigle characters using toCharArray()
        System.out.println("toCharArray() Method");
        String s5="Hello Anjana";
        char[] c=s5.toCharArray();
        for(char v:c) 
        {
        System.out.println(v);
        }
        System.out.println();
        
        //split()
        System.out.println("split method");
        String st="New String Methods";
        String[] stArr=st.split(" ");
        for(String tmp:stArr)
        {
        	  System.out.println(tmp);
        }
        
     }

}

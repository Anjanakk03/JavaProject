package controlStatements;

public class ForTask1 {

	public static void main(String[] args) 
	{
		System.out.println("Display numbers from 1 to 10");
    	
    	for(int i=1;i<=10;i++)
    	
    	{
    		System.out.println(i);
    	}
	
    	System.out.println("Display multiple of 5"); // i*5
    	System.out.println("---------------------");
       for(int j=1;j<=10;j++)
       {
    	   System.out.println((j+"*"+5)+"="+j*5);
       }
	}

}

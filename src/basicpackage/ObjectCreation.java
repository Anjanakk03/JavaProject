package basicpackage;

   public class ObjectCreation
     {
      public static void main(String[] args)
        {
    	ObjectCreation obj2=new ObjectCreation();
    	obj2.sub();
    	obj2.add();
    	obj2.div();
    	obj2.product();
        }
      public void sub()
        {
    	  int a=10,b=5;
    	  int c;
    	  c=a-b;
    	  System.out.println(c); 
        }
      public void add()
      {
    	  int a=10,b=5;
    	  int c;	  
  	      c=a+b;
  	      System.out.println(c);
      }
      
      public void div()
      {
    	  int a=10,b=5;
    	  int c;	  
  	      c=a/b;
  	      System.out.println(c);
      }
      public void product()
      {
    	  int a=10,b=5;
    	  int c;	  
  	      c=a*b;
  	      System.out.println(c);
      }
    
     }

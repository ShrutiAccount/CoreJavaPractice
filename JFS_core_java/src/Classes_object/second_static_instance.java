package Classes_object;

public class second_static_instance {

	public static void main(String[] args)
	{
            Aeroplane one = new Aeroplane();
            Aeroplane two =new Aeroplane ();
            
            one.pilot="ABC";
            two.pilot="DEF";
            
            Aeroplane.fly();
            Aeroplane.fly();
     }

}

  class Aeroplane
{
	  static String name="AIR INDIA";
	   String pilot ;
	   
	   
	   public static void fly()
	   {
		   System.out.println(name);
		   System.out.println("Aeroplane is in the air..");
	
		   
	   }
	 
	 
	
	
	
	
	
}

package Classes_object;

public class second_return_keyword
{

	public static void main(String[] args)
	{
		Student student=new Student();
		student.demo();
		student.showvalue()	;	
		double value=student.showvalue();
		System.out.println(value);
		
	}
}
	
	 class Student
	 {
		 double value;
	 
	 
	  public double showvalue()
	{
		System.out.println("This is returning some value.."+100.20);
		return 100.20;
		
	}
	
    public void demo()
    {
    	
    System.out.println("This returns nothing...");
    	
    }
	 
	 

}



	
	


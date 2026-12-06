package practice;

public class pp {
	 

int a=20;
	int b;

		pp(){
			this(10);
			System.out.println("1st constructor run "+a);
			
		}
		pp(int a){
			System.out.println("another constructor "+a);
			
		}
	
	 
	 public static void main(String[]args)
	 {
		pp obj= new pp();
		
	 }
 }
 
 


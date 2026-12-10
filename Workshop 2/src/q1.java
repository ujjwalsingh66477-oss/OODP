class Vehicle{
	void start() {
		System.out.println("This vehicle");
		
	}
}
class car extends Vehicle{
      @Override 
	void start() {
		
		System.out.println("This is a car");
	}
}
public class q1 {
	public static void main(String[] args) {
		car c=new car();
		c.start();
	}

}

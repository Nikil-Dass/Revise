package sample;

public class PolymorphismMethodOverRiding1 {
	public void animal() {
		System.out.println("Zoo");
	}
	
public static  void main(String[] args) {
	PolymorphismMethodOverRiding1 obj = new PolymorphismMethodOverRiding1();
	obj.animal();
	
	PolymorphismMethodOverRiding2 obj2=new PolymorphismMethodOverRiding2();
	obj2.animal();
}
}

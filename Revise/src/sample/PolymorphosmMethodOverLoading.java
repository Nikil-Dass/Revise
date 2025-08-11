package sample;

public class PolymorphosmMethodOverLoading {
	public  void stud(String name) {
		System.out.println(name);
	}
public  void stud(int age) {
	System.out.println(age);
	}
public  void stud(boolean isactive) {
	System.out.println(isactive);
}
public  void stud(long ph) {
	System.out.println(ph);
}
 public static void main(String[] args) {
	 PolymorphosmMethodOverLoading  obj=new PolymorphosmMethodOverLoading();
	 obj.stud("Nikil");
	 obj.stud(24);
	 obj.stud(true);
	 obj.stud(963258455);
	 
 }
}

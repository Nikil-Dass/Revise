package sample;

public class SonInheritance extends FatherInheritance {
   public void education() {
	   System.out.println("studies");
   }
   public static void main(String[] args) {
	   SonInheritance obj=new  SonInheritance();
	   obj.education();
	   obj.salary();
	   obj.work();
   }
}

package sample;

public class AbstractionInterfaceAbstraction2  implements AbstractInterfaceAbstarction1{
	public void current() {System.out.println("KOTAK");}
	public  void savings() {System.out.println("BOI");}
	public void entry() {System.out.println("IOB");}
	public static void main(String[] args) {
		AbstractionInterfaceAbstraction2 obj= new AbstractionInterfaceAbstraction2();
		obj.current();
		obj.entry();
		obj.savings();
	}
}

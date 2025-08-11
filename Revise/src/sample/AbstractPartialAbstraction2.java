package sample;

public class AbstractPartialAbstraction2  extends AbstractPartialAbstraion1{
    public void current() {
    	System.out.println("Banking");
    }
    	public void savings(){System.out.println("axis");}
    	public void entry() {System.out.println("Sbi");}
    	public static void main(String[] args) {
    		AbstractPartialAbstraction2 obj = new AbstractPartialAbstraction2();
    		obj.current();
    		obj.saving();
    		obj.savings();
    		obj.entry();
    	}
 
}

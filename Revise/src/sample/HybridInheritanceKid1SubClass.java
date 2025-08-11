package sample;

public class HybridInheritanceKid1SubClass extends HybridIneritanceMomSuperClass {
        public void kids1() {
        	System.out.println("first standard");
        }
        public static void  main(String[] args) {
        	HybridInheritanceKid1SubClass  obj = new HybridInheritanceKid1SubClass();
        	obj.kids1();
        	obj.Mummy();
        }
}

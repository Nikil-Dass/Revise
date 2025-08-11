package sample;

public class HybridInheritanceKid2SubClass extends HybridIneritanceMomSuperClass {
        public void kids2() {
        	System.out.println("third standard");
        }
        public static void  main(String[] args) {
        	HybridInheritanceKid2SubClass  obj = new HybridInheritanceKid2SubClass();
        
        	obj.Mummy();
        	obj.kids2();
        }
}

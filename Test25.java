sealed class A{
	public void test_A(){
	System.out.println("A class");
	}
}
//parent class
sealed class B permits D,E{
	public void test_B(){
	System.out.println("B class");
	}
}
final class C{
	public void test_C(){
	System.out.println("C class");
	}
}
//child class
non-sealed class D extends B{
	public void test_D(){
	System.out.println("D class from B");
	}
}
final class E extends B{
	public void test_E(){
	System.out.println("E class from B");
	}
}

final class F extends A{
	public void test_F(){
	System.out.println("F class from A");
	}
}

non-sealed class G extends A{
	public void test_G(){
	System.out.println("G class from A");
	}
}

class H extends G{
	public void test_H(){
	System.out.println("H class from G");
	}
}
sealed class I extends G permits J{
	public void test_I(){
	System.out.println("I class from G");
	}
}

final class J extends I{
	public void test_J(){
	System.out.println("J class from I");
	}
}
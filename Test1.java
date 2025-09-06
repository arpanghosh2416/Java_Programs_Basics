//It is not necessary for a class to have objects.
//Class have objects(attributes) and methods(behaviour)
//Bytecode is a language(which is not a machine level language) which needs to be converted into binary level language.
//Bytecode is an assembly level language.
//Java compiler is not a true compiler... Why? It is known as pseudo compiler. It only checks the syntax of the code.Why?
// Basically a compiler converts a high level language to low level language. So in that sense, java's compiler is not a true compiler as it converts into assembly level language.
class A{
	void test(){
		System.out.println("hi");
	}
	
}
class B{}

class C{}
class D{}


/*
Why binary language is not platform independent?
When a source code gets compiled, the high level language gets converted to low level language.
Now when a machine recognize the low level language it simply creates a tight bonding with that low level language and gets system embedded. This process is know as tight coupling. The moment it becomes system embedded, it gets system specific.
Bytecode is not  a low level language so it remains loose coupling.
*/
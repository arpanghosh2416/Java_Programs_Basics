class A{
int a;
String b;
A(int a,String b){
	/*a=a; // local variable = parameter value
	b=b;
	0
	null*/
	
	this.a=a; // this.instance variable = local parameter variable
	this.b=b;
	
}

void display(){
	System.out.println(a);
	System.out.println(b);
}

}

class B{
	public static void main(String ...args){
	A a = new A(10,"Arpan");
	a.display();
}
}

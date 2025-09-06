class A{
	void test(){
		System.out.println("test");
	}
	void test1(){
		System.out.println("test1");
	}
	void test2(){
		System.out.println("test2");
	}

}
class B{
		
		static public void main(String ...args){
		System.out.println("Running last");
		System.out.println(Thread.currentThread().getName());
	}
	static {
		System.out.println("Running fifth");
		System.out.println(Thread.currentThread().getName()+" thread");
	}
	static{
		System.out.println("Running first");
		System.out.println(Thread.currentThread().getName()+" thread");
		
	}
	
	static{
		System.out.println("Running second");
		System.out.println(Thread.currentThread().getName()+" thread");
		
	}
	static{
		System.out.println("Running third");
		System.out.println(Thread.currentThread().getName()+" thread");
		
	}
	static{
		System.out.println("Running fourth");
		System.out.println(Thread.currentThread().getName()+" thread");
		
	}
}
//Main thread 2 part: 1)psvm (compulsory) 2) static block
//static block is not compulsory, but if it is present jvm runs first in static block.
//JVM applies "merge and sequence" algorithm in all of the static blocks.
/*
static{
		System.out.println("Running fifth");
		System.out.println(Thread.currentThread().getName()+" thread");
		System.out.println("Running first");
		System.out.println(Thread.currentThread().getName()+" thread");
		System.out.println("Running second");
		System.out.println(Thread.currentThread().getName()+" thread");
		System.out.println("Running third");
		System.out.println(Thread.currentThread().getName()+" thread");
		System.out.println("Running fourth");
		System.out.println(Thread.currentThread().getName()+" thread");
}
*/
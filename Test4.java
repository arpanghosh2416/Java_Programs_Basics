class A{
	public static void main(String ...args){
		/*
		System.out.println(System.getProperty("java.version"));
		System.out.println(System.getProperty("java.vendor"));
		System.out.println(System.getProperty("java.vendor.url"));
		System.out.println(System.getProperty("os.name"));
		System.out.println(System.getProperty("os.version"));
		System.out.println(System.getProperty("os.arch"));
		System.out.println(System.getProperty("java.vm.version"));
		System.out.println(System.getProperty("java.vm.vendor"));
		System.out.println(System.getProperty("java.vm.name"));
		*/
		/*
		System.out.print("Hello");
		System.out.print(System.getProperty("line.separator")); //--> When we are writing ln with System.out.print, this line gets executed. 
		System.out.print("World");
		*/
		System.out.println(System.getProperty("username"));
		System.out.println(System.getProperty("password"));
		
	}
}
// javac <filename>.java -->  java -Dusername="Arpan" -Dpassword=1234
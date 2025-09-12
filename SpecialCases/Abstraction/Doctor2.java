abstract class Doctor2{
	
int a=10;
static int  b = 20;
	public abstract void doctorExam();
	public abstract void hosIntern();
	public abstract void mbbs();
	public abstract void generalFiveYears();
	public void hs(){
		System.out.println("HS --> Science should be greater than 80%");
	}
	static void hsBiology(){
		System.out.println("HS-Biology --> Must have a score more than 85% "+b);
	}
}
abstract class ChamberSpecial extends Doctor2{
    public abstract void chamberExp(int exp);
}
class Cardiologist extends ChamberSpecial{

	@Override
	public void doctorExam(){
		System.out.println("Doctor Exam should be given and score must be above 90%");
	}
	@Override
	public void hosIntern(){
	System.out.println("Doctor should intern atleast a small private hospital");
	}
	@Override
	public void mbbs(){
	System.out.println("Doctor should degree of atleast 5 years full time");
	}
	@Override
	public void generalFiveYears(){
	System.out.println("Doctor should have a experience of more than 3 years"); 
	}
	@Override
	public void chamberExp(int exp){
	System.out.println("Chamber experience of more than "+exp+" years"); 
	}
	@Override
	public void hs(){
	System.out.println("HS --> Science should be greater than 85%");
	}
	public static void hsBiology(){
		System.out.println("HS-Biology --> Must have a score more than 90% for Cardiologist "+b);
	}
	public static void main(String args[])
	{
		Cardiologist doc = new Cardiologist();
		doc.hs();
		doc.doctorExam();
		doc.hosIntern();
		doc.mbbs();
		doc.generalFiveYears();
		doc.chamberExp(2);
		doc.hs();
		hsBiology();
		System.out.println(doc.a);
		System.out.println(b);
	}


}

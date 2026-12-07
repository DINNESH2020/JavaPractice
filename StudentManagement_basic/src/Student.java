//business logic class
public class Student {
	int stdid;
	String stdname;
	long stdmobileno;
	String stdemailid;
	int stdm1marks,stdm2marks,stdm3marks,stdtotalmarks;
	double stdpercentage;
	char stdgrade;
	static int totalmarks = 300;
	static int totalnoofstudents;
	

	//methods
	void display(){//type1
		System.out.println("Student [stdid=" + stdid + ", stdname=" + stdname + ", stdmobileno=" + stdmobileno + ", stdemailid="
				+ stdemailid + ", stdm1marks=" + stdm1marks + ", stdm2marks=" + stdm2marks + ", stdm3marks="
				+ stdm3marks + ", stdtotalmarks=" + stdtotalmarks + ", stdpercentage=" + stdpercentage + ", stdgrade="
				+ stdgrade + "]");
	}
	static void incTotalNoOfStudents(){//type1
		totalnoofstudents++;
		
	}
	static void decTotalNoOfStudents(){//type1
		totalnoofstudents--;
		
	}
	int calcStdTotalMarks() {//type3
		return stdm1marks + stdm2marks + stdm3marks;
	
	}
	double calcPercentage(int total){//type4
	return total*100/totalmarks;
	}
void assignGrade(double percentage)//type-2
{
	if(percentage>75.0) {
		stdgrade='A';
	}else if(percentage >65.0 && percentage <=75.0){
		stdgrade='B';
	}else if(percentage >55.0 && percentage <=65.0){
		stdgrade='C';
	}else if(percentage >45.0 && percentage <=55.0){
		stdgrade='D';
	}else if(percentage >35.0 && percentage <=45.0){
		stdgrade='E';
	}else {
		stdgrade='F';
	}
}
}

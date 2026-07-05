class StudentController{
 	void calculate(StudentModel sm){
		int total=sm.getM1()+sm.getM2()+sm.getM3();
		sm.setTotal(total);
		double avg=sm.getTotal()/3.0;
		sm.setAvg(avg);
		if(sm.getAvg() >=90){
			sm.setGrade("A");
		}
		else if(sm.getAvg() >=75){
			sm.setGrade("B");
		}
		else if(sm.getAvg() >=60){
			sm.setGrade("C");
		}
		else if(sm.getAvg() >=40){
			sm.setGrade("D");
		}
		else {
			sm.setGrade("Fail");
		}
	}
}

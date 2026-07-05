class StudentMain{
	public static void main(String args[]){
		StudentModel sm=new StudentModel();
		sm.setM1(100);
		sm.setM2(56);
		sm.setM3(49);
		StudentController sc=new StudentController();
		sc.calculate(sm);
		System.out.println("Total="+sm.getTotal());
		System.out.println("Average="+sm.getAvg());
		System.out.println("Grade="+sm.getGrade());
	}
}

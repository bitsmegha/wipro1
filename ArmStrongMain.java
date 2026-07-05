public class ArmStrongMain{
	public static void main(String args[]){
	ArmStrongModel am=new ArmStrongModel();
	am.setNum(153);
	ArmStrongController ac=new ArmStrongController();
	ac.ArmStrongNum(am);
	System.out.println(am.getNum());
}
}

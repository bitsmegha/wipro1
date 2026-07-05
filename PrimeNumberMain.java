class PrimeNumberMain{
	public static void main(String args[]) {
		PrimeNumberModel pm=new PrimeNumberModel();
		pm.setNum(15);
		PrimeNumberController pc=new PrimeNumberController();
		pc.primenumber(pm);
		System.out.println(pm.getNum());
	} 
}                           
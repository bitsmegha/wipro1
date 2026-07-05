class ArmStrongController{
	public void ArmStrongNum(ArmStrongModel am){
	
	while(am.getNum()>0){
	am.setRem(am.getNum()%10);
	am.setSum(am.getSum()+(am.getRem()*am.getRem()*am.getRem()));
	am.setNum(am.getNum()/10);

}
}
}

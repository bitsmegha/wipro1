class ReverseController{
	public void ReverseNumber(ReverseModel rm){
	while(rm.getNum()>0){
	rm.setRem(rm.getNum()%10);
	rm.setRev(rm.getRev() * 10 + rm.getRem());
	rm.setNum(rm.getNum()/10);
	}
	}
}

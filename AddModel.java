class AddModel{
	private int nOne,nTwo,result;

	public int getNOne(){
	return this.nOne;
	}

	public void setNOne(int n){
	this.nOne=n;
	} 

	public int getNTwo(){
	return this.nTwo;
	}
	
	public void setNTwo(int n){
	this.nTwo=n;
	}

	
	public int getResult(){
	return this.result;
	}
	
	public void setResult(int n){
	this.result=n;
	}
	public void add(){
		this.setResult(this.getNOne()+this.getNTwo());
	}
}
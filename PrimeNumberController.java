class PrimeNumberController{
	void primenumber(PrimeNumberModel pm){


        int count = 0;

        for (int i = 1; i <= pm.getNum(); i++) {
            if (pm.getNum() % i == 0) {
                count++;
            }
        }

        if (count == 2)
            System.out.println(pm.getNum()+" is a Prime Number");
        else
            System.out.println(pm.getNum()+" is not a Prime Number");
   	}
}

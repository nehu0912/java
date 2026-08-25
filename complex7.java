class complex
{
	int real,imag;
	complex(){
	}
	complex(int real1,int imag1)
	{
		real=real1;
		imag=imag1;
	}
	complex addcomplex(complex c1,complex c2)
	{
		complex CSum=new complex();
		CSum.real=c1.real+c2.real;
		CSum.imag=c1.imag+c2.imag;
		return CSum;
	}
	complex subcomplex(complex c1,complex c2)
	{
		complex CSub= new complex();
        CSub.real = c1.real - c2.real;
        CSub.imag = c1.imag - c2.imag;
        return CSub;

	}
	complex mulcomplex(complex c1,complex c2)
	{
		complex CMul=new complex();
		CMul.real=c1.real*c2.real-c1.imag*c2.imag;
		CMul.imag=c1.real*c2.imag+c1.imag*c2.real;
		return CMul;
	}
}
class complex7
{
	public static void main(String[] args)
	{
		complex c1=new complex(4,8);
		complex c2=new complex(5,7);
		complex c3=new complex();
		
		c3=c3.addcomplex(c1,c2);
		System.out.println("SUM:"+c3.real + "+i"+c3.imag);
		
		c3=c3.mulcomplex(c1,c2);
		System.out.println("MUL:"+c3.real+"+i"+c3.imag);
		
		c3 = c3.subcomplex(c1,c2);
        System.out.println("Sub: " + c3.real + " + i" + c3.imag);
	
	}
}
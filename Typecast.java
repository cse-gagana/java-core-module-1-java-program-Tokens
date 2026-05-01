class Typecast
{
	public static void main(String [] args)
	{
		byte b=35;
		short s1=b;
		System.out.println(s1);
		short s2=135;
		byte b1=(byte)s2;
		System.out.println(b1);
		short s3=125;
		char ch=(char)s3;
		System.out.println(ch);
		char ch1='A';
		short s4=(short)ch1;
		System.out.println(s4);
		byte b2=77;
		char ch2=(char)b2;
		System.out.println(ch2);
		char ch3='C';
		byte b3=(byte)ch3;
		System.out.println(b3);
		int a=25;
		float f1=a;
		float f2=2.56f;
		int b5=(int)f2;
		float f3=2.5f;
		long l1=12345678l;
		float f4=l1;
		System.out.println(f4);
		long l2=1234561234l;
		double d4=l2;
		System.out.println(d4);
		double d5=45.79;
		long l3=(long)d5;
		System.out.println(l3);
	}
}
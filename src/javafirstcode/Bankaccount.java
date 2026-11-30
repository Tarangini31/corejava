package javafirstcode;

public class Bankaccount {
	 static int accountno=1;
	String holdername;
	int mobileno;
	int IFSCcode;
	int balance;

	public static void main(String[] args) {
		Bankaccount a = new Bankaccount();
		Bankaccount b = new Bankaccount();
		Bankaccount c = new Bankaccount();
	    accountno++;
		a.holdername = "Tarangini";
		a.mobileno = 111;
		a.IFSCcode = 11;
		a.balance = 100;
		a.details();
	    accountno++;
		b.holdername = "aaa";
		b.mobileno = 22;
		b.IFSCcode = 22;
		b.balance = 200;
		b.details();
		accountno++;
		c.holdername = "ccc";
		c.mobileno = 333;
		c.IFSCcode = 33;
		c.balance = 300;
		c.details();
	}
	void details() {
		System.out.println(accountno+"  "+holdername+"  "+mobileno+"  "+IFSCcode+"  "+balance);	
	}
}
	/*static int t;	


	public static void main(String[] args) 
	{ 
Bankaccount a=new Bankaccount();		
Bankaccount b=new Bankaccount();		
Bankaccount c=new Bankaccount();	
a.t=1;
System.out.println(t);
     a.det();
     b.det();
     c.det();
	}
	
	static void det() {
		t++;
		System.out.println(t);
	}
}*/

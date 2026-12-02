package javafirstcode;

public class Test2 {

	static int employeeid;
	String employeename;
	long mobileno;
	String depname;

	public static void main(String[] args) {
		details();
	}

	static void details() {
		Test2 a = new Test2();
		Test2 b = new Test2();
		Test2 c = new Test2();
		a.employeeid = 101;
		a.employeename = "Tarangini";
		a.mobileno = 123;
		a.depname = "dev";

		a.completion();
		employeeid++;

		b.employeename = "a";
		b.mobileno = 124;
		b.depname = "frontend";

		b.completion();
		employeeid++;
		c.employeename = "b";
		c.mobileno = 125;
		c.depname = "database";

		c.completion();

	}

	void completion() {
		System.out.println(employeeid + " " + employeename + " " + mobileno + " " + depname);

	}

}
